<template>
  <footer class="footer">
    <div class="inner">
      <div class="left">
        <strong>Postzegelveilig Friesland & Postzegelhandel H. Zondervan</strong>
        <span>© {{ new Date().getFullYear() }}</span>
      </div>
      <nav class="links">
        <a href="#">Over ons</a>
        <a href="#">Terms</a>
        <a href="#">Privacy</a>
        <a href="#">Contact</a>
      </nav>
    </div>
  </footer>
</template>

<style scoped>
.footer {
  margin-top: 30px;
  border-top: 1px solid var(--border);
  background: color-mix(in oklch, var(--bg) 85%, transparent);
}
.inner {
  max-width: 1100px;
  margin: 0 auto;
  padding: 16px 20px 26px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  flex-wrap: wrap;
}
.left { display: flex; gap: 10px; align-items: center }
.links { display: flex; gap: 14px }
.links a { color: var(--text); text-decoration: none }
.links a:hover { color: var(--text-h) }
</style>
