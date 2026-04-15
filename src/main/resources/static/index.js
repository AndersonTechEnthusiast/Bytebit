/* ────────────────────────────────────────────
   CURSOR
──────────────────────────────────────────── */
const cursor = document.getElementById('cursor');
const ring   = document.getElementById('cursorRing');
let mx = 0, my = 0, rx = 0, ry = 0;
document.addEventListener('mousemove', e => { mx = e.clientX; my = e.clientY; });
(function animCursor() {
  rx += (mx - rx) * 0.12;
  ry += (my - ry) * 0.12;
  cursor.style.left = mx + 'px'; cursor.style.top = my + 'px';
  ring.style.left = rx + 'px';  ring.style.top  = ry + 'px';
  requestAnimationFrame(animCursor);
})();
document.querySelectorAll('a,button,[data-index]').forEach(el => {
  el.addEventListener('mouseenter', () => { cursor.classList.add('hover'); ring.classList.add('hover'); });
  el.addEventListener('mouseleave', () => { cursor.classList.remove('hover'); ring.classList.remove('hover'); });
});

/* ────────────────────────────────────────────
   NAV SCROLL
──────────────────────────────────────────── */
const nav = document.getElementById('mainNav');
window.addEventListener('scroll', () => {
  nav.classList.toggle('scrolled', window.scrollY > 40);
});

/* ────────────────────────────────────────────
   HERO CANVAS — floating particle / product field
──────────────────────────────────────────── */
(function heroCanvas() {
  const canvas = document.getElementById('heroCanvas');
  const ctx = canvas.getContext('2d');
  let W, H, particles = [], mouse = { x: 0, y: 0 };

  function resize() {
    W = canvas.width  = canvas.offsetWidth;
    H = canvas.height = canvas.offsetHeight;
  }
  window.addEventListener('resize', resize);
  resize();

  document.addEventListener('mousemove', e => {
    const r = canvas.getBoundingClientRect();
    mouse.x = e.clientX - r.left;
    mouse.y = e.clientY - r.top;
  });

  // Product 3D objects — drawn with canvas 2D as stylized silhouettes
  const products = [
    {
      name: 'SSD NX-9 Ultra', spec: '7.400 MB/s · NVMe Gen5',
      draw: drawSSD
    },
    {
      name: 'Disco Externo NX-D', spec: '2TB · USB-C 3.2 Gen2',
      draw: drawHDD
    },
    {
      name: 'Flash Drive NX-U', spec: '256GB · USB 3.2 · AES-256',
      draw: drawUSB
    }
  ];

  let currentProduct = 0;
  let productAngle = 0;
  let productAlpha = 1;
  let productScale = 1;
  let transitioning = false;
  let transProgress = 0;

  // Particles
  for (let i = 0; i < 80; i++) {
    particles.push({
      x: Math.random(),
      y: Math.random(),
      r: Math.random() * 1.5 + 0.3,
      speed: Math.random() * 0.0004 + 0.0001,
      angle: Math.random() * Math.PI * 2,
      pulse: Math.random() * Math.PI * 2,
    });
  }

  // dot nav
  const dots = document.querySelectorAll('.dot');
  dots.forEach(d => {
    d.addEventListener('click', () => {
      const idx = parseInt(d.dataset.index);
      if (idx !== currentProduct && !transitioning) {
        startTransition(idx);
      }
    });
  });

  function startTransition(idx) {
    transitioning = true;
    transProgress = 0;
    setTimeout(() => {
      currentProduct = idx;
      const p = products[currentProduct];
      document.getElementById('prodName').textContent = p.name;
      document.getElementById('prodSpec').textContent = p.spec;
      dots.forEach((d, i) => d.classList.toggle('active', i === currentProduct));
    }, 350);
    setTimeout(() => { transitioning = false; }, 700);
  }

  // Auto rotate
  setInterval(() => {
    if (!transitioning) {
      const next = (currentProduct + 1) % products.length;
      startTransition(next);
    }
  }, 4000);

  function drawSSD(ctx, cx, cy, scale, angle) {
    ctx.save();
    ctx.translate(cx, cy);
    ctx.rotate(angle * 0.1);
    ctx.scale(scale, scale);

    // Body — isometric slab
    const w = 130, h = 40, d = 20;
    const ia = Math.sin(angle * 0.3) * 0.08;

    // Top face
    const grad = ctx.createLinearGradient(-w/2, -h/2, w/2, h/2);
    grad.addColorStop(0, 'rgba(200,190,175,0.95)');
    grad.addColorStop(0.4, 'rgba(140,130,118,0.95)');
    grad.addColorStop(1, 'rgba(80,74,66,0.95)');
    ctx.beginPath();
    ctx.roundRect(-w/2, -h/2, w, h, 8);
    ctx.fillStyle = grad;
    ctx.shadowColor = 'rgba(200,169,110,0.4)';
    ctx.shadowBlur = 30;
    ctx.fill();

    // NVMe connector notch
    ctx.fillStyle = 'rgba(30,28,24,0.9)';
    ctx.beginPath();
    ctx.roundRect(-w/2 + 4, -h/2 + 6, 24, h-12, 3);
    ctx.fill();

    // Gold label stripe
    const lg = ctx.createLinearGradient(-w/2 + 40, 0, w/2 - 10, 0);
    lg.addColorStop(0, 'rgba(200,169,110,0.15)');
    lg.addColorStop(0.5, 'rgba(200,169,110,0.5)');
    lg.addColorStop(1, 'rgba(200,169,110,0.15)');
    ctx.fillStyle = lg;
    ctx.beginPath();
    ctx.roundRect(-w/2 + 38, -4, w - 55, 8, 2);
    ctx.fill();

    // Reflection
    const ref = ctx.createLinearGradient(-w/2, -h/2, -w/2, 0);
    ref.addColorStop(0, 'rgba(255,255,255,0.15)');
    ref.addColorStop(1, 'rgba(255,255,255,0)');
    ctx.fillStyle = ref;
    ctx.beginPath();
    ctx.roundRect(-w/2 + 2, -h/2 + 2, w - 4, h/2 - 2, 6);
    ctx.fill();

    // Chips
    for (let i = 0; i < 4; i++) {
      ctx.fillStyle = 'rgba(50,45,38,0.9)';
      ctx.beginPath();
      ctx.roundRect(-w/2 + 40 + i * 20, -h/2 + 10, 14, h - 20, 2);
      ctx.fill();
    }

    ctx.restore();
  }

  function drawHDD(ctx, cx, cy, scale, angle) {
    ctx.save();
    ctx.translate(cx, cy);
    ctx.rotate(angle * 0.05 + Math.sin(angle * 0.15) * 0.03);
    ctx.scale(scale, scale);

    const w = 100, h = 130, r = 12;

    // Body
    const g = ctx.createLinearGradient(-w/2, -h/2, w/2, h/2);
    g.addColorStop(0, 'rgba(185,178,168,0.95)');
    g.addColorStop(1, 'rgba(90,85,78,0.95)');
    ctx.beginPath();
    ctx.roundRect(-w/2, -h/2, w, h, r);
    ctx.fillStyle = g;
    ctx.shadowColor = 'rgba(200,169,110,0.35)';
    ctx.shadowBlur = 28;
    ctx.fill();

    // USB-C port
    ctx.fillStyle = 'rgba(20,18,14,0.95)';
    ctx.beginPath();
    ctx.roundRect(-12, h/2 - 18, 24, 10, 4);
    ctx.fill();

    // Activity light
    ctx.beginPath();
    ctx.arc(w/2 - 14, -h/2 + 14, 4, 0, Math.PI*2);
    ctx.fillStyle = `rgba(200,169,110,${0.5 + Math.sin(angle * 2) * 0.4})`;
    ctx.shadowColor = 'rgba(200,169,110,0.8)';
    ctx.shadowBlur = 10;
    ctx.fill();
    ctx.shadowBlur = 0;

    // Reflection stripe
    const ref2 = ctx.createLinearGradient(-w/2, -h/2, -w/2 + w * 0.4, -h/2 + h * 0.4);
    ref2.addColorStop(0, 'rgba(255,255,255,0.18)');
    ref2.addColorStop(1, 'rgba(255,255,255,0)');
    ctx.fillStyle = ref2;
    ctx.beginPath();
    ctx.roundRect(-w/2 + 2, -h/2 + 2, w * 0.45, h * 0.45, r - 2);
    ctx.fill();

    // Logo etched
    ctx.strokeStyle = 'rgba(200,169,110,0.3)';
    ctx.lineWidth = 1;
    ctx.font = '700 11px Syne, sans-serif';
    ctx.fillStyle = 'rgba(200,169,110,0.4)';
    ctx.textAlign = 'center';
    ctx.fillText('NX·D', 0, 6);

    ctx.restore();
  }

  function drawUSB(ctx, cx, cy, scale, angle) {
    ctx.save();
    ctx.translate(cx, cy);
    ctx.rotate(angle * 0.12 - Math.PI * 0.1);
    ctx.scale(scale, scale);

    const w = 30, h = 110;

    // Cap
    const cg = ctx.createLinearGradient(-w/2, -h/2, w/2, -h/2 + 28);
    cg.addColorStop(0, 'rgba(210,200,185,0.95)');
    cg.addColorStop(1, 'rgba(120,112,100,0.95)');
    ctx.beginPath();
    ctx.roundRect(-w/2, -h/2, w, 28, [8, 8, 2, 2]);
    ctx.fillStyle = cg;
    ctx.shadowColor = 'rgba(200,169,110,0.3)';
    ctx.shadowBlur = 20;
    ctx.fill();

    // Body
    const bg = ctx.createLinearGradient(-w/2, -h/2 + 28, w/2, h/2);
    bg.addColorStop(0, 'rgba(50,46,40,0.97)');
    bg.addColorStop(0.5, 'rgba(35,32,28,0.97)');
    bg.addColorStop(1, 'rgba(25,23,20,0.97)');
    ctx.beginPath();
    ctx.roundRect(-w/2 + 2, -h/2 + 26, w - 4, h - 38, [2, 2, 6, 6]);
    ctx.fillStyle = bg;
    ctx.fill();

    // USB connector
    const ug = ctx.createLinearGradient(-w/2, h/2 - 22, w/2, h/2);
    ug.addColorStop(0, 'rgba(180,170,155,0.9)');
    ug.addColorStop(1, 'rgba(100,94,84,0.9)');
    ctx.beginPath();
    ctx.roundRect(-10, h/2 - 24, 20, 24, [2, 2, 3, 3]);
    ctx.fillStyle = ug;
    ctx.fill();
    // connector inner
    ctx.fillStyle = 'rgba(20,18,14,0.9)';
    ctx.beginPath();
    ctx.rect(-8, h/2 - 21, 16, 12);
    ctx.fill();

    // Gold ring detail
    ctx.strokeStyle = 'rgba(200,169,110,0.5)';
    ctx.lineWidth = 1.5;
    ctx.beginPath();
    ctx.roundRect(-w/2 + 2, -h/2 + 28, w - 4, 4, 1);
    ctx.stroke();

    // LED
    ctx.beginPath();
    ctx.arc(0, -h/2 + 38, 3, 0, Math.PI*2);
    ctx.fillStyle = `rgba(200,169,110,${0.4 + Math.sin(angle * 3) * 0.5})`;
    ctx.shadowColor = 'rgba(200,169,110,0.9)';
    ctx.shadowBlur = 8;
    ctx.fill();
    ctx.shadowBlur = 0;

    // Capacity text
    ctx.font = '500 8px DM Sans, sans-serif';
    ctx.fillStyle = 'rgba(200,169,110,0.4)';
    ctx.textAlign = 'center';
    ctx.fillText('256 GB', 0, h/2 - 34);

    ctx.restore();
  }

  let t = 0;
  function draw() {
    ctx.clearRect(0, 0, W, H);
    t += 0.012;
    if (transitioning) transProgress = Math.min(1, transProgress + 0.04);

    // Parallax offset from mouse
    const px = (mouse.x / W - 0.5) * 30;
    const py = (mouse.y / H - 0.5) * 20;

    // Particles
    particles.forEach(p => {
      p.pulse += p.speed * 60;
      const x = (p.x + p.speed * t * 0.4) % 1;
      const y = (p.y + Math.sin(p.pulse) * 0.0003) % 1;
      const dist = Math.hypot(mouse.x / W - x, mouse.y / H - y);
      const alpha = 0.08 + Math.sin(p.pulse) * 0.06 + (dist < 0.2 ? (0.2 - dist) * 0.5 : 0);
      ctx.beginPath();
      ctx.arc(x * W + px * 0.3, y * H + py * 0.3, p.r, 0, Math.PI * 2);
      ctx.fillStyle = `rgba(200,169,110,${alpha})`;
      ctx.fill();
    });

    // Connection lines
    for (let i = 0; i < particles.length; i++) {
      for (let j = i + 1; j < particles.length; j++) {
        const pi = particles[i], pj = particles[j];
        const dx = pi.x - pj.x, dy = pi.y - pj.y;
        const dist = Math.sqrt(dx * dx + dy * dy);
        if (dist < 0.08) {
          ctx.beginPath();
          ctx.moveTo(pi.x * W, pi.y * H);
          ctx.lineTo(pj.x * W, pj.y * H);
          ctx.strokeStyle = `rgba(200,169,110,${(1 - dist / 0.08) * 0.04})`;
          ctx.lineWidth = 0.5;
          ctx.stroke();
        }
      }
    }

    // Product render
    const p = products[currentProduct];
    const alpha = transitioning
      ? (transProgress < 0.5 ? 1 - transProgress * 2 : (transProgress - 0.5) * 2)
      : 1;
    const sc = transitioning
      ? (transProgress < 0.5 ? 1 - transProgress * 0.2 : 0.8 + (transProgress - 0.5) * 0.4)
      : 1;

    ctx.globalAlpha = alpha;
    p.draw(ctx, W / 2 + px, H / 2 + py - 30, sc, t);
    ctx.globalAlpha = 1;

    requestAnimationFrame(draw);
  }
  draw();
})();

/* ────────────────────────────────────────────
   PRODUCT CANVAS (showcase section)
──────────────────────────────────────────── */
(function productShowcase() {
  const canvas = document.getElementById('productCanvas');
  const ctx = canvas.getContext('2d');
  let t = 0;

  function drawSSDMini(ctx, cx, cy, angle) {
    ctx.save();
    ctx.translate(cx, cy);
    ctx.rotate(angle * 0.08);

    const w = 170, h = 52, r = 10;

    const g = ctx.createLinearGradient(-w/2, -h/2, w/2, h/2);
    g.addColorStop(0, 'rgba(220,210,195,0.98)');
    g.addColorStop(0.35, 'rgba(155,145,132,0.98)');
    g.addColorStop(1, 'rgba(70,65,58,0.98)');
    ctx.beginPath();
    ctx.roundRect(-w/2, -h/2, w, h, r);
    ctx.fillStyle = g;
    ctx.shadowColor = 'rgba(200,169,110,0.5)';
    ctx.shadowBlur = 40;
    ctx.fill();

    // connector
    ctx.fillStyle = 'rgba(22,20,17,0.95)';
    ctx.beginPath();
    ctx.roundRect(-w/2 + 4, -h/2 + 8, 26, h - 16, 4);
    ctx.fill();

    // chips
    for (let i = 0; i < 5; i++) {
      const chipG = ctx.createLinearGradient(0, -h/2 + 10, 0, h/2 - 10);
      chipG.addColorStop(0, 'rgba(70,65,55,0.95)');
      chipG.addColorStop(1, 'rgba(40,37,32,0.95)');
      ctx.fillStyle = chipG;
      ctx.beginPath();
      ctx.roundRect(-w/2 + 42 + i * 22, -h/2 + 10, 16, h - 20, 3);
      ctx.fill();
    }

    // gold line
    const ll = ctx.createLinearGradient(-w/2, 0, w/2, 0);
    ll.addColorStop(0, 'rgba(200,169,110,0)');
    ll.addColorStop(0.4, 'rgba(200,169,110,0.7)');
    ll.addColorStop(1, 'rgba(200,169,110,0)');
    ctx.fillStyle = ll;
    ctx.fillRect(-w/2 + 40, -1.5, w - 55, 3);

    // NX label
    ctx.font = 'bold 11px Syne, sans-serif';
    ctx.fillStyle = 'rgba(200,169,110,0.6)';
    ctx.textAlign = 'right';
    ctx.fillText('NX-9 ULTRA', w/2 - 10, 5);

    // reflection
    const ref = ctx.createLinearGradient(-w/2, -h/2, -w/2, 0);
    ref.addColorStop(0, 'rgba(255,255,255,0.18)');
    ref.addColorStop(1, 'rgba(255,255,255,0)');
    ctx.fillStyle = ref;
    ctx.beginPath();
    ctx.roundRect(-w/2 + 2, -h/2 + 2, w - 4, h/2 - 4, r - 2);
    ctx.fill();

    ctx.restore();
  }

  function frame() {
    ctx.clearRect(0, 0, 220, 220);
    t += 0.01;
    drawSSDMini(ctx, 110, 110, t);
    requestAnimationFrame(frame);
  }
  frame();
})();

/* ────────────────────────────────────────────
   PARALLAX ON SCROLL
──────────────────────────────────────────── */
window.addEventListener('scroll', () => {
  const sy = window.scrollY;
  const grid = document.querySelector('.hero-grid');
  if (grid) grid.style.transform = `translateY(${sy * 0.3}px)`;
});

/* ────────────────────────────────────────────
   INTERSECTION OBSERVER — fade in features
──────────────────────────────────────────── */
const observer = new IntersectionObserver(entries => {
  entries.forEach(e => {
    if (e.isIntersecting) {
      e.target.style.opacity = '1';
      e.target.style.transform = 'translateY(0)';
    }
  });
}, { threshold: 0.1 });

document.querySelectorAll('.feature-card').forEach((el, i) => {
  el.style.opacity = '0';
  el.style.transform = 'translateY(30px)';
  el.style.transition = `opacity 0.7s cubic-bezier(0.23,1,0.32,1) ${i * 0.08}s, transform 0.7s cubic-bezier(0.23,1,0.32,1) ${i * 0.08}s`;
  observer.observe(el);
});

document.querySelectorAll('.showcase-text, .showcase-visual').forEach((el, i) => {
  el.style.opacity = '0';
  el.style.transform = 'translateY(40px)';
  el.style.transition = `opacity 0.9s cubic-bezier(0.23,1,0.32,1) ${i * 0.15}s, transform 0.9s cubic-bezier(0.23,1,0.32,1) ${i * 0.15}s`;
  observer.observe(el);
});