// ── CURSOR
const cursor = document.getElementById('cursor');
const ring = document.getElementById('cursorRing');
let mx = 0, my = 0, rx = 0, ry = 0;
document.addEventListener('mousemove', e => { mx = e.clientX; my = e.clientY; });
function animCursor() {
  rx += (mx - rx) * 0.15;
  ry += (my - ry) * 0.15;
  cursor.style.left = mx + 'px';
  cursor.style.top = my + 'px';
  ring.style.left = rx + 'px';
  ring.style.top = ry + 'px';
  requestAnimationFrame(animCursor);
}
animCursor();

// ── AVATAR GENERATOR
function drawAvatar(canvasId, seed, size) {
  const canvas = document.getElementById(canvasId);
  if (!canvas) return;
  canvas.width = size; canvas.height = size;
  const ctx = canvas.getContext('2d');
  // Deterministic from seed
  const hash = seed.split('').reduce((a, c) => a * 31 + c.charCodeAt(0), 0);
  const hue = Math.abs(hash) % 360;
  const palette = [
    [hue, '60%', '30%'], [hue, '40%', '50%'], [hue + 30, '50%', '40%']
  ];
  // BG gradient
  const grad = ctx.createRadialGradient(size/2, size/2, 0, size/2, size/2, size/2);
  grad.addColorStop(0, `hsl(${palette[1][0]},${palette[1][1]},${palette[1][2]})`);
  grad.addColorStop(1, `hsl(${palette[0][0]},${palette[0][1]},${palette[0][2]})`);
  ctx.beginPath();
  ctx.arc(size/2, size/2, size/2, 0, Math.PI*2);
  ctx.fillStyle = grad;
  ctx.fill();
  // Geometric pattern
  ctx.save();
  ctx.clip();
  const rng = (n) => Math.abs(Math.sin(hash * n)) ;
  for (let i = 0; i < 3; i++) {
    ctx.beginPath();
    ctx.arc(rng(i+1) * size, rng(i+2) * size, size * 0.3 * rng(i+3), 0, Math.PI*2);
    ctx.fillStyle = `hsla(${hue + i*40}, 70%, 70%, 0.15)`;
    ctx.fill();
  }
  // Initials
  const initials = seed.split(' ').map(w => w[0]).join('').slice(0,2).toUpperCase();
  ctx.restore();
  ctx.font = `bold ${size*0.34}px 'Syne', sans-serif`;
  ctx.fillStyle = 'rgba(255,255,255,0.9)';
  ctx.textAlign = 'center';
  ctx.textBaseline = 'middle';
  ctx.shadowColor = 'rgba(0,0,0,0.3)';
  ctx.shadowBlur = 4;
  ctx.fillText(initials, size/2, size/2 + 1);
}

// ── PRODUCT PHOTO GENERATOR
function drawProductScene(canvasId, type, w, h) {
  const canvas = document.getElementById(canvasId);
  if (!canvas) return;
  canvas.width = w; canvas.height = h;
  const ctx = canvas.getContext('2d');
  
  // Dark ambient BG
  const bg = ctx.createLinearGradient(0, 0, w, h);
  bg.addColorStop(0, '#0a0a0a');
  bg.addColorStop(1, '#111');
  ctx.fillStyle = bg;
  ctx.fillRect(0, 0, w, h);

  // Glow
  const glow = ctx.createRadialGradient(w/2, h*0.6, 0, w/2, h*0.6, w*0.6);
  glow.addColorStop(0, 'rgba(200,169,110,0.1)');
  glow.addColorStop(1, 'transparent');
  ctx.fillStyle = glow;
  ctx.fillRect(0, 0, w, h);

  // Grid lines
  ctx.strokeStyle = 'rgba(255,255,255,0.03)';
  ctx.lineWidth = 1;
  for (let x = 0; x < w; x += 30) { ctx.beginPath(); ctx.moveTo(x,0); ctx.lineTo(x,h); ctx.stroke(); }
  for (let y = 0; y < h; y += 30) { ctx.beginPath(); ctx.moveTo(0,y); ctx.lineTo(w,y); ctx.stroke(); }

  if (type === 'desk') {
    // Desk surface
    const desk = ctx.createLinearGradient(0, h*0.55, 0, h);
    desk.addColorStop(0, '#1a1a1a');
    desk.addColorStop(1, '#0d0d0d');
    ctx.fillStyle = desk;
    ctx.fillRect(0, h*0.55, w, h*0.45);
    
    // Monitor outline
    ctx.strokeStyle = 'rgba(200,169,110,0.2)';
    ctx.lineWidth = 1.5;
    ctx.strokeRect(w*0.1, h*0.05, w*0.8, h*0.45);
    ctx.strokeStyle = 'rgba(200,169,110,0.1)';
    ctx.fillStyle = '#0f0f0f';
    ctx.fillRect(w*0.1+1, h*0.05+1, w*0.8-2, h*0.45-2);

    // SSD on desk
    const sx = w*0.35, sy = h*0.58, sw = w*0.3, sh = h*0.12;
    const g = ctx.createLinearGradient(sx, sy, sx+sw, sy+sh);
    g.addColorStop(0, '#2a2a2a');
    g.addColorStop(0.5, '#333');
    g.addColorStop(1, '#1e1e1e');
    ctx.fillStyle = g;
    roundRect(ctx, sx, sy, sw, sh, 6);
    ctx.fill();
    ctx.strokeStyle = 'rgba(200,169,110,0.3)';
    ctx.lineWidth = 1;
    roundRect(ctx, sx, sy, sw, sh, 6);
    ctx.stroke();
    
    // LED
    ctx.beginPath();
    ctx.arc(sx + sw - 10, sy + sh/2, 3, 0, Math.PI*2);
    ctx.fillStyle = '#c8a96e';
    ctx.shadowColor = '#c8a96e';
    ctx.shadowBlur = 8;
    ctx.fill();
    ctx.shadowBlur = 0;

    // Label
    ctx.font = `bold ${w*0.04}px 'Syne', sans-serif`;
    ctx.fillStyle = 'rgba(200,169,110,0.7)';
    ctx.textAlign = 'center';
    ctx.fillText('NX-9 ULTRA', sx + sw/2, sy + sh/2 + 4);

  } else if (type === 'pendrive') {
    // Pendrive centered
    const px = w*0.35, py = h*0.2, pw = w*0.3, ph = h*0.55;
    const g = ctx.createLinearGradient(px, py, px+pw, py+ph);
    g.addColorStop(0, '#2a2a2a');
    g.addColorStop(1, '#1a1a1a');
    ctx.fillStyle = g;
    roundRect(ctx, px, py, pw, ph, 12);
    ctx.fill();
    ctx.strokeStyle = 'rgba(200,169,110,0.35)';
    ctx.lineWidth = 1;
    roundRect(ctx, px, py, pw, ph, 12);
    ctx.stroke();

    // USB connector
    const ux = px + pw*0.25, uy = py + ph*0.8, uw = pw*0.5, uh = ph*0.15;
    ctx.fillStyle = '#888';
    roundRect(ctx, ux, uy, uw, uh, 3);
    ctx.fill();
    
    // Logo
    ctx.font = `bold ${w*0.035}px 'Syne', sans-serif`;
    ctx.fillStyle = 'rgba(200,169,110,0.6)';
    ctx.textAlign = 'center';
    ctx.fillText('NX', px + pw/2, py + ph*0.25);
    ctx.font = `${w*0.025}px 'Syne', sans-serif`;
    ctx.fillText('FLASH', px + pw/2, py + ph*0.35);

    // LED
    ctx.beginPath();
    ctx.arc(px + pw/2, py + ph*0.5, 4, 0, Math.PI*2);
    ctx.fillStyle = '#c8a96e';
    ctx.shadowColor = '#c8a96e';
    ctx.shadowBlur = 12;
    ctx.fill();
    ctx.shadowBlur = 0;

    // Reflection
    ctx.fillStyle = 'rgba(255,255,255,0.03)';
    roundRect(ctx, px+4, py+4, pw*0.4, ph*0.4, 10);
    ctx.fill();

  } else if (type === 'gaming') {
    // Gaming setup scene
    // Ambient purple-blue glow for gaming
    const gm = ctx.createRadialGradient(w*0.3, h*0.5, 0, w*0.3, h*0.5, w*0.5);
    gm.addColorStop(0, 'rgba(100,80,255,0.06)');
    gm.addColorStop(1, 'transparent');
    ctx.fillStyle = gm;
    ctx.fillRect(0, 0, w, h);

    // Monitor
    ctx.fillStyle = '#111';
    roundRect(ctx, w*0.05, h*0.05, w*0.65, h*0.5, 6);
    ctx.fill();
    ctx.strokeStyle = 'rgba(100,80,255,0.25)';
    ctx.lineWidth = 1;
    roundRect(ctx, w*0.05, h*0.05, w*0.65, h*0.5, 6);
    ctx.stroke();

    // Monitor glow
    const mg = ctx.createLinearGradient(w*0.05, h*0.05, w*0.7, h*0.55);
    mg.addColorStop(0, 'rgba(50,30,120,0.4)');
    mg.addColorStop(1, 'rgba(20,10,60,0.6)');
    ctx.fillStyle = mg;
    roundRect(ctx, w*0.06, h*0.06, w*0.63, h*0.48, 5);
    ctx.fill();

    // RGB line
    const rainbow = ctx.createLinearGradient(0, h*0.56, w, h*0.56);
    rainbow.addColorStop(0, '#6040ff');
    rainbow.addColorStop(0.33, '#c8a96e');
    rainbow.addColorStop(0.66, '#40c0ff');
    rainbow.addColorStop(1, '#6040ff');
    ctx.fillStyle = rainbow;
    ctx.fillRect(w*0.05, h*0.55, w*0.65, 2);

    // Keyboard
    ctx.fillStyle = '#1a1a1a';
    roundRect(ctx, w*0.05, h*0.65, w*0.55, h*0.2, 4);
    ctx.fill();
    // Keys
    ctx.fillStyle = 'rgba(100,80,255,0.15)';
    for (let i = 0; i < 10; i++) {
      for (let j = 0; j < 4; j++) {
        roundRect(ctx, w*0.07 + i*(w*0.05), h*0.67 + j*(h*0.04), w*0.04, h*0.03, 2);
        ctx.fill();
      }
    }

    // SSD card on right
    const sx = w*0.75, sy = h*0.35, sw = w*0.2, sh = h*0.12;
    const sg = ctx.createLinearGradient(sx, sy, sx+sw, sy+sh);
    sg.addColorStop(0, '#252525');
    sg.addColorStop(1, '#1a1a1a');
    ctx.fillStyle = sg;
    roundRect(ctx, sx, sy, sw, sh, 5);
    ctx.fill();
    ctx.strokeStyle = 'rgba(200,169,110,0.3)';
    ctx.lineWidth = 1;
    roundRect(ctx, sx, sy, sw, sh, 5);
    ctx.stroke();
    ctx.font = `bold ${w*0.028}px 'Syne', sans-serif`;
    ctx.fillStyle = 'rgba(200,169,110,0.7)';
    ctx.textAlign = 'center';
    ctx.fillText('NX-9', sx+sw/2, sy+sh/2+2);
    
    // LED dot
    ctx.beginPath();
    ctx.arc(sx + sw - 8, sy + sh/2, 3, 0, Math.PI*2);
    ctx.fillStyle = '#c8a96e';
    ctx.shadowColor = '#c8a96e';
    ctx.shadowBlur = 8;
    ctx.fill();
    ctx.shadowBlur = 0;
  }
}

function roundRect(ctx, x, y, w, h, r) {
  ctx.beginPath();
  ctx.moveTo(x + r, y);
  ctx.lineTo(x + w - r, y);
  ctx.quadraticCurveTo(x + w, y, x + w, y + r);
  ctx.lineTo(x + w, y + h - r);
  ctx.quadraticCurveTo(x + w, y + h, x + w - r, y + h);
  ctx.lineTo(x + r, y + h);
  ctx.quadraticCurveTo(x, y + h, x, y + h - r);
  ctx.lineTo(x, y + r);
  ctx.quadraticCurveTo(x, y, x + r, y);
  ctx.closePath();
}

// Draw all avatars
drawAvatar('avatar-feat', 'Rafael Drummond', 48);
drawAvatar('av1', 'Gustavo Alves', 36);
drawAvatar('av2', 'Beatriz Neves', 36);
drawAvatar('av3', 'Lucas Mendes', 36);
drawAvatar('av4', 'Ana Julia Costa', 36);
drawAvatar('av5', 'Thiago Ramos', 36);
drawAvatar('av6', 'Camila Fonseca', 36);
drawAvatar('av7', 'Pedro Vasconcelos', 36);
drawAvatar('av8', 'Mariana Luz', 36);
drawAvatar('av9', 'Fernando Carvalho', 36);
drawAvatar('video-av', 'Thiago Ramos', 44);

// Draw product scenes
setTimeout(() => {
  drawProductScene('photo-1', 'desk', 600, 200);
  drawProductScene('photo-2', 'pendrive', 600, 180);
  drawProductScene('photo-3', 'gaming', 600, 220);
}, 100);

// ── FILTER PILLS
document.querySelectorAll('.pill').forEach(pill => {
  pill.addEventListener('click', function() {
    document.querySelectorAll('.pill').forEach(p => p.classList.remove('active'));
    this.classList.add('active');
  });
});

// ── SCROLL REVEAL
const revealEls = document.querySelectorAll('.reveal');
const observer = new IntersectionObserver((entries) => {
  entries.forEach((entry, i) => {
    if (entry.isIntersecting) {
      setTimeout(() => entry.target.classList.add('visible'), 0);
    }
  });
}, { threshold: 0.1 });
revealEls.forEach(el => observer.observe(el));

// ── LIKE BUTTONS
document.querySelectorAll('.card-like').forEach(btn => {
  btn.addEventListener('click', function() {
    const num = parseInt(this.textContent.trim());
    this.innerHTML = `<svg viewBox="0 0 24 24" fill="currentColor" stroke="currentColor" stroke-width="2" width="14" height="14"><path d="M14 9V5a3 3 0 0 0-3-3l-4 9v11h11.28a2 2 0 0 0 2-1.7l1.38-9a2 2 0 0 0-2-2.3H14z"/><path d="M7 22H4a2 2 0 0 1-2-2v-7a2 2 0 0 1 2-2h3"/></svg>${num + 1}`;
    this.style.color = 'var(--accent)';
  });
});

// ── NAV SCROLL
window.addEventListener('scroll', () => {
  const nav = document.getElementById('mainNav');
  nav.style.background = window.scrollY > 20
    ? 'rgba(8,8,8,0.95)'
    : 'rgba(8,8,8,0.85)';
});