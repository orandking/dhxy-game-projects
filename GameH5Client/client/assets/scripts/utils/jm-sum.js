(function attachJmSum(global) {
  'use strict';

  function encodeCount(value) {
    let input = Math.max(0, Math.trunc(Number(value) || 0)) + 1341;
    let sign = 1;
    if (input < 0) {
      sign = -1;
      input = -input;
    }
    let seed = 1;
    let width = input !== 0 ? Math.floor(Math.log10(input)) : 0;
    let output = seed;
    seed += 3;
    if (seed === 3) seed = 1;
    else if (seed === 10) seed = 5;
    seed = width !== 0 ? seed % width : 0;
    const verifyDigit = (input + 4) % 10;
    for (let index = width; index >= 0; index -= 1) {
      output = output * 10 + (input % 10);
      if (seed === index) output = output * 10 + verifyDigit;
      input = Math.trunc(input / 10);
    }
    return output * sign;
  }

  function decodeCount(value) {
    let input = Math.trunc(Number(value));
    if (!Number.isFinite(input) || input === 0) return 0;
    let sign = 1;
    if (input < 0) {
      sign = -1;
      input = -input;
    }
    let output = 0;
    let width = Math.floor(Math.log10(input));
    let seed = Math.trunc(input / Math.pow(10, width));
    width -= 2;
    let verifySource = 0;
    let verifyTarget = 0;
    const branch = seed >> 2;
    if (branch === 0) {
      seed += 3;
      if (seed === 3) seed = 1;
      else if (seed === 10) seed = 5;
      seed = width !== 0 ? seed % width : 0;
      width += 1;
      for (let index = 0; index <= width; index += 1) {
        const digit = input % 10;
        if (seed === index) {
          verifySource = digit - 4;
          if (verifySource < 0) verifySource += 10;
        } else {
          if (index === width) verifyTarget = digit;
          output = output * 10 + digit;
        }
        input = Math.trunc(input / 10);
      }
    } else if (branch === 1) {
      seed += 3;
      if (seed === 3) seed = 1;
      else if (seed === 10) seed = 5;
      seed = width !== 0 ? seed % width : 0;
      width += 1;
      for (let index = 0; index <= width; index += 1) {
        const digit = input % 10;
        if (seed === index) {
          verifySource = digit - 2;
          if (verifySource < 0) verifySource += 10;
        } else {
          if (width >= 2 ? index === width - 1 : index === width) verifyTarget = digit;
          output = output * 10 + digit;
        }
        input = Math.trunc(input / 10);
      }
    } else if (branch === 2) {
      seed += 3;
      if (seed === 3) seed = 1;
      else if (seed === 10) seed = 5;
      seed = width !== 0 ? seed % width : 0;
      width += 1;
      for (let index = 0; index <= width; index += 1) {
        const digit = input % 10;
        if (seed === index) {
          verifySource = digit - 1;
          if (verifySource < 0) verifySource += 10;
        } else {
          if (index === width) verifyTarget = digit;
          output = output * 10 + digit;
        }
        input = Math.trunc(input / 10);
      }
    } else {
      return null;
    }
    if (verifySource !== verifyTarget) return null;
    const decoded = (output - 1341) * sign;
    return decoded >= 0 ? decoded : null;
  }

  global.DHXY_JM_SUM = Object.freeze({ encodeCount, decodeCount });
})(window);
