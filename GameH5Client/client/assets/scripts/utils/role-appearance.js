(() => {
  const HUMAN_SPECIES_RE = /^(200|210|220|230)\d{2}$/;
  const HUMAN_SKIN_RE = /^(200|210|220|230)\d{3}$/;

  function firstValue(source, keys, fallback = '') {
    for (const key of keys) {
      if (source && source[key] !== undefined && source[key] !== null && source[key] !== '') return source[key];
    }
    return fallback;
  }

  function numericToken(value) {
    const match = String(value || '').match(/\d+/);
    return match ? match[0] : '';
  }

  function speciesId(role = {}) {
    return numericToken(firstValue(role, ['species_id', 'speciesId', 'race_id', 'raceId'], ''));
  }

  function normalizeSkinToken(value) {
    const token = numericToken(value);
    if (!token) return '';
    if (HUMAN_SPECIES_RE.test(token)) return `${token}0`;
    return token;
  }

  function parseSkinString(rawSkin = '') {
    const entries = String(rawSkin || '').split('|').map(item => item.trim()).filter(Boolean);
    const parsed = {
      raw: String(rawSkin || ''),
      baseSkin: '',
      effects: [],
      ornaments: [],
      trails: [],
      wings: [],
      titleEffects: [],
    };
    entries.forEach(entry => {
      const prefix = entry.charAt(0).toUpperCase();
      const body = entry.slice(1);
      if (!body) return;
      if (prefix === 'S') parsed.baseSkin = normalizeSkinToken(body) || parsed.baseSkin;
      else if (prefix === 'X') parsed.effects.push(body);
      else if (prefix === 'P') parsed.ornaments.push(body);
      else if (prefix === 'J') parsed.trails.push(body);
      else if (prefix === 'B') parsed.wings.push(body);
      else if (prefix === 'C') parsed.titleEffects.push(body);
    });
    return parsed;
  }

  function baseSkin(role = {}, defaultSkin = '400507') {
    const parsed = parseSkinString(firstValue(role, ['skin', 'SKIN'], ''));
    if (parsed.baseSkin) return parsed.baseSkin;

    const rawSkin = String(firstValue(role, ['skin', 'SKIN'], ''));
    const directSkin = rawSkin.match(/^(\d+)$/)?.[1] || rawSkin.match(/S(\d+)/i)?.[1] || '';
    const normalizedDirect = normalizeSkinToken(directSkin);
    if (normalizedDirect) return normalizedDirect;

    const directModel = normalizeSkinToken(firstValue(role, ['model', 'MODEL'], ''));
    if (directModel) return directModel;

    const directSpecies = normalizeSkinToken(speciesId(role));
    return directSpecies || defaultSkin;
  }

  function headPath(role = {}, defaultHead = '/assets/img/head/20001.png') {
    const sid = speciesId(role);
    if (sid) return `/assets/img/head/${sid}.png`;
    const skin = baseSkin(role, '');
    if (HUMAN_SKIN_RE.test(skin)) return `/assets/img/head/${skin.slice(0, 5)}.png`;
    return defaultHead;
  }

  function feixingSkins(role = {}) {
    const feixingId = Number(firstValue(role, ['feixing_id', 'feixingId'], 0)) || 0;
    const order = Number(firstValue(role, ['feixinglorder', 'feixingLorder'], 0)) || 0;
    if (!feixingId || !order) return [];
    const levelKey = Number(`${Math.max(0, order - 1)}${feixingId}`);
    if (!Number.isFinite(levelKey)) return [];
    return [
      String(150000 + levelKey),
      String(150100 + levelKey),
      '151000',
    ];
  }

  function isHumanSkin(skin) {
    return HUMAN_SKIN_RE.test(String(skin || ''));
  }

  window.DHXY_ROLE_APPEARANCE = {
    baseSkin,
    feixingSkins,
    headPath,
    isHumanSkin,
    normalizeSkinToken,
    numericToken,
    parseSkinString,
    speciesId,
  };
})();
