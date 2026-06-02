(() => {
  const HIDDEN_CLASS = 'dev-only-hidden';

  function toggleElements(ids = [], visible = false) {
    ids.forEach(id => {
      const element = document.getElementById(id);
      if (!element) return;
      element.classList.toggle(HIDDEN_CLASS, !visible);
    });
  }

  function installDeveloperMode({ toggleId, panelId, fallbackIds = [] } = {}) {
    const toggle = toggleId ? document.getElementById(toggleId) : null;
    const panel = panelId ? document.getElementById(panelId) : null;
    let enabled = false;

    function apply(next) {
      enabled = !!next;
      if (panel) panel.classList.toggle('hidden', !enabled);
      if (toggle) toggle.textContent = enabled ? '收起调试' : '调试';
      toggleElements(fallbackIds, enabled);
      return enabled;
    }

    if (toggle) {
      toggle.addEventListener('click', () => apply(!enabled));
    }
    apply(false);

    return {
      apply,
      isEnabled: () => enabled,
      open() {
        return apply(true);
      },
    };
  }

  window.DHXY_DEVELOPER_MODE = {
    HIDDEN_CLASS,
    installDeveloperMode,
  };
})();
