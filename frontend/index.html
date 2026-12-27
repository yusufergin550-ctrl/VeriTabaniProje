const STORAGE_KEY = "otel_pms_session_v1";

const state = {
  apiBase: "http://localhost:8080",
  token: "",
  user: "",
  rol: "",
  view: "",
};

const AYLAR = ["Oca", "Şub", "Mar", "Nis", "May", "Haz", "Tem", "Ağu", "Eyl", "Eki", "Kas", "Ara"];

const $ = (id) => document.getElementById(id);

function esc(val) {
  return String(val ?? "")
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;");
}

function money(val) {
  const num = Number(val ?? 0);
  return num.toLocaleString("tr-TR", { minimumFractionDigits: 2, maximumFractionDigits: 2 }) + " ₺";
}

function fmtDateTime(val) {
  if (!val) return "—";
  return String(val).replace("T", " ").slice(0, 16);
}

function badgeClass(durum) {
  const d = String(durum ?? "").toUpperCase();
  if (["BOS", "ONAYLI", "TAMAMLANDI", "GIRIS", "INSERT", "NAKIT"].includes(d)) return "ok";
  if (["BEKLEMEDE", "BEKLIYOR", "TEMIZLIKTE", "UPDATE", "KART"].includes(d)) return "warn";
  if (["DOLU", "CIKIS"].includes(d)) return "info";
  if (["IPTAL", "BAKIMDA", "DELETE"].includes(d)) return "err";
  return "gray";
}

function badge(val) {
  return `<span class="badge ${badgeClass(val)}">${esc(val ?? "—")}</span>`;
}

function toast(msg, type = "ok") {
  const wrap = $("toastWrap");
  const el = document.createElement("div");
  el.className = `toast ${type}`;
  el.textContent = msg;
  wrap.appendChild(el);
  setTimeout(() => el.remove(), 4000);
}

function showAuthMsg(msg, type = "err") {
  const box = $("authMsg");
  box.textContent = msg;
  box.className = `alert ${type}`;
}

function clearAuthMsg() {
  const box = $("authMsg");
  box.className = "alert hidden";
}

function saveSession() {
  localStorage.setItem(STORAGE_KEY, JSON.stringify({
    apiBase: state.apiBase,
    token: state.token,
    user: state.user,
    rol: state.rol,
  }));
}

function loadSession() {
  try {
    const raw = JSON.parse(localStorage.getItem(STORAGE_KEY) || "null");
    if (raw && raw.token) {
      state.apiBase = raw.apiBase || "http://localhost:8080";
      state.token = raw.token;
      state.user = raw.user || "";
      state.rol = raw.rol || "";
      $("apiBase").value = state.apiBase;
      return true;
    }
  } catch (_) {}
  return false;
}

async function api(path, options = {}) {
  const base = state.apiBase.replace(/\/+$/, "");
  const headers = { "Content-Type": "application/json", ...(options.headers || {}) };
  if (state.token && options.auth !== false) {
    headers["Authorization"] = "Bearer " + state.token;
  }
  const res = await fetch(base + path, {
    method: options.method || "GET",
    headers,
    body: options.body ? JSON.stringify(options.body) : undefined,
  });
  const text = await res.text();
  let data = null;
  if (text) {
    try { data = JSON.parse(text); } catch (_) { data = text; }
  }
  const pill = $("apiPillText");
  if (pill) pill.textContent = `HTTP ${res.status}`;
  if (!res.ok) {
    const errMsg =
      (data && typeof data === "object" && (data.hata || data.message || JSON.stringify(data.alanlar || data))) ||
      (typeof data === "string" && data) ||
      `HTTP ${res.status}`;
    const error = new Error(errMsg);
    error.status = res.status;
    error.data = data;
    throw error;
  }
  return data;
}

/* ==================== AUTH ==================== */
function switchAuthTab(tab) {
  clearAuthMsg();
  document.querySelectorAll(".seg-btn").forEach(b => b.classList.toggle("active", b.dataset.authTab === tab));
  $("loginForm").classList.toggle("hidden", tab !== "login");
  $("registerForm").classList.toggle("hidden", tab !== "register");
}

function fillDemo(user, pass) {
  $("loginUser").value = user;
  $("loginPass").value = pass;
}

async function handleLogin(e) {
  e.preventDefault();
  clearAuthMsg();
  state.apiBase = $("apiBase").value.trim().replace(/\/+$/, "") || "http://localhost:8080";
  try {
    const data = await api("/api/auth/login", {
      method: "POST",
      auth: false,
      body: {
        kullaniciAdi: $("loginUser").value.trim(),
        sifre: $("loginPass").value,
      },
    });
    state.token = data.token;
    state.user = data.kullaniciAdi;
    state.rol = data.rol;
    saveSession();
    enterApp();
    toast(`Hoş geldiniz, ${state.user}!`);
  } catch (err) {
    showAuthMsg(err.message || "Giriş başarısız", "err");
  }
}

async function handleRegister(e) {
  e.preventDefault();
  clearAuthMsg();
  state.apiBase = $("apiBase").value.trim().replace(/\/+$/, "") || "http://localhost:8080";
  try {
    const dogum = $("regDogum").value || null;
    await api("/api/auth/register", {
      method: "POST",
      auth: false,
      body: {
        kullaniciAdi: $("regUser").value.trim(),
        sifre: $("regPass").value,
        ad: $("regAd").value.trim(),
        soyad: $("regSoyad").value.trim(),
        tcPasaportNo: $("regTc").value.trim(),
        telefon: $("regTel").value.trim() || null,
        email: $("regEmail").value.trim(),
        dogumTarihi: dogum,
      },
    });
    $("loginUser").value = $("regUser").value.trim();
    switchAuthTab("login");
    showAuthMsg("Kayıt oluşturuldu! Şimdi giriş yapabilirsiniz.", "ok");
  } catch (err) {
    showAuthMsg(err.message || "Kayıt başarısız", "err");
  }
}

function logout() {
  localStorage.removeItem(STORAGE_KEY);
  state.token = "";
  state.user = "";
  state.rol = "";
  $("appShell").classList.add("hidden");
  $("authScreen").classList.remove("hidden");
  clearAuthMsg();
}

/* ==================== NAVIGATION ==================== */
function getMenu() {
  if (state.rol === "MISAFIR") {
    return [
      { group: "Misafir İşlemleri" },
      { id: "m-bos", label: "Boş Oda Ara", title: "Boş Oda Arama", sub: "Stored Procedure (sp_bos_odalar) ile tarih ve oda tipine göre müsait odalar" },
      { id: "m-rez", label: "Rezervasyonlarım", title: "Rezervasyonlarım", sub: "Kendi rezervasyonlarınızı görüntüleyin ve iptal edin" },
      { id: "m-konak", label: "Geçmiş Konaklamalarım", title: "Geçmiş Konaklamalarım", sub: "Tamamlanan ve aktif konaklamalarınız" },
    ];
  }
  const menu = [
    { group: "Günlük Operasyon" },
    { id: "r-bugun", label: "Günlük Giriş / Çıkış", title: "Günlük Giriş / Çıkış & Oda Durumu", sub: "vw_bugun_giris_cikis ve vw_oda_durum görünümleri" },
    { id: "r-misafir", label: "Misafirler", title: "Misafir Yönetimi", sub: "Misafir listeleme, ekleme, güncelleme ve silme" },
    { id: "r-rez", label: "Rezervasyonlar", title: "Rezervasyon Yönetimi", sub: "Çakışma kontrolü trigger ile veritabanı seviyesinde uygulanır" },
    { id: "r-konak", label: "Check-in / Check-out", title: "Konaklama, Ek Hizmet ve Check-out", sub: "sp_konaklama_toplam_hesapla ve tek transaction sp_checkout" },
    { id: "r-odeme", label: "Ödemeler", title: "Ödeme Geçmişi", sub: "Alınan tüm nakit ve kart ödemeleri" },
    { id: "r-temizlik", label: "Temizlik Kayıtları", title: "Oda Temizlik Kayıtları", sub: "Tamamlanan temizlikler TEMIZLIKTE odaları BOS durumuna geçirir" },
  ];
  if (state.rol === "YONETICI") {
    menu.push(
      { group: "Yönetim" },
      { id: "y-rapor", label: "Rapor & Grafikler", title: "Aylık Doluluk ve Gelir Raporu", sub: "sp_aylik_doluluk_gelir_raporu ve 12 aylık grafik görünümü" },
      { id: "y-oda", label: "Odalar", title: "Oda Yönetimi", sub: "Oda CRUD işlemleri" },
      { id: "y-odatip", label: "Oda Tipleri", title: "Oda Tipi Yönetimi", sub: "Standart, Deluxe, Suit tanım ve temel fiyatları" },
      { id: "y-sezon", label: "Sezon Fiyatları", title: "Sezon Fiyatları", sub: "Tarih aralığına göre dinamik gecelik fiyatlar" },
      { id: "y-hizmet", label: "Ek Hizmetler", title: "Ek Hizmet Kataloğu", sub: "Kahvaltı, spa, otopark, oda servisi vb." },
      { id: "y-personel", label: "Personel", title: "Personel Yönetimi", sub: "Resepsiyon, kat görevlisi ve yöneticiler" },
      { id: "y-log", label: "İşlem Logları", title: "Veritabanı İşlem Logları", sub: "Trigger tarafından doldurulan islem_log denetim geçmişi" },
    );
  }
  return menu;
}

function enterApp() {
  $("authScreen").classList.add("hidden");
  $("appShell").classList.remove("hidden");
  $("userName").textContent = state.user;
  $("userRole").textContent = state.rol;
  $("userAvatar").textContent = (state.user[0] || "U").toUpperCase();
  const menu = getMenu();
  renderNav(menu);
  const first = menu.find(m => m.id);
  if (first) navigate(first.id);
}

function renderNav(menu) {
  $("sideNav").innerHTML = menu.map(item => {
    if (item.group) return `<div class="nav-group">${esc(item.group)}</div>`;
    return `<button type="button" class="nav-btn" data-view="${item.id}" onclick="navigate('${item.id}')">${esc(item.label)}</button>`;
  }).join("");
}

async function navigate(viewId) {
  state.view = viewId;
  const item = getMenu().find(m => m.id === viewId);
  if (!item) return;
  document.querySelectorAll(".nav-btn").forEach(b => b.classList.toggle("active", b.dataset.view === viewId));
  $("pageTitle").textContent = item.title;
  $("pageSub").textContent = item.sub;
  $("viewContent").innerHTML = `<div class="card"><div class="muted">Yükleniyor...</div></div>`;
  try {
    await VIEWS[viewId]();
  } catch (err) {
    $("viewContent").innerHTML = `<div class="alert err">Hata: ${esc(err.message)}</div>`;
    toast(err.message, "err");
  }
}

/* ==================== VIEWS ==================== */
const VIEWS = {
  /* --- MISAFIR --- */
  async "m-bos"() {
    const tipler = await api("/api/oda-tipleri");
    const today = new Date().toISOString().slice(0, 10);
    const tomorrow = new Date(Date.now() + 86400000 * 2).toISOString().slice(0, 10);
    $("viewContent").innerHTML = `
      <div class="card">
        <div class="form-row">
          <div class="field"><label>Giriş Tarihi</label><input id="mbGiris" type="date" value="${today}" /></div>
          <div class="field"><label>Çıkış Tarihi</label><input id="mbCikis" type="date" value="${tomorrow}" /></div>
          <div class="field grow"><label>Oda Tipi</label>
            <select id="mbTip">
              <option value="">Tüm Tipler</option>
              ${tipler.map(t => `<option value="${t.id}">${esc(t.ad)} (kapasite: ${t.kapasite}, ${money(t.temelFiyat)})</option>`).join("")}
            </select>
          </div>
          <div class="field"><label>Kişi Sayısı</label><input id="mbKisi" type="number" min="1" value="2" style="width:90px" /></div>
          <button class="btn primary" onclick="searchBosOdalar()">Boş Oda Ara</button>
        </div>
      </div>
      <div class="card">
        <div class="card-head"><h3>Müsait Odalar</h3></div>
        <div class="table-wrap">
          <table>
            <thead><tr><th>Oda No</th><th>Kat</th><th>Oda Tipi</th><th>Kapasite</th><th>Temel Fiyat</th><th>İşlem</th></tr></thead>
            <tbody id="mbBody"><tr><td colspan="6" class="empty">Tarih seçip "Boş Oda Ara" butonuna tıklayın.</td></tr></tbody>
          </table>
        </div>
      </div>`;
  },

  async "m-rez"() {
    const list = await api("/api/rezervasyonlar/benim");
    $("viewContent").innerHTML = `
      <div class="card">
        <div class="card-head"><h3>Rezervasyonlarım (${list.length})</h3><button class="btn ghost sm" onclick="navigate('m-rez')">Yenile</button></div>
        <div class="table-wrap">
          <table>
            <thead><tr><th>ID</th><th>Oda</th><th>Tip</th><th>Giriş</th><th>Çıkış</th><th>Kişi</th><th>Durum</th><th>İşlem</th></tr></thead>
            <tbody>
              ${list.length ? list.map(r => `
                <tr>
                  <td>${r.id}</td>
                  <td>${esc(r.oda?.odaNumarasi)}</td>
                  <td>${esc(r.oda?.odaTipi?.ad)}</td>
                  <td>${esc(r.girisTarihi)}</td>
                  <td>${esc(r.cikisTarihi)}</td>
                  <td>${r.kisiSayisi}</td>
                  <td>${badge(r.durum)}</td>
                  <td>${["BEKLEMEDE", "ONAYLI"].includes(r.durum) ? `<button class="btn danger sm" onclick="cancelMyRez(${r.id})">İptal Et</button>` : "—"}</td>
                </tr>`).join("") : `<tr><td colspan="8" class="empty">Henüz rezervasyonunuz yok.</td></tr>`}
            </tbody>
          </table>
        </div>
      </div>`;
  },

  async "m-konak"() {
    const list = await api("/api/konaklamalar/benim");
    $("viewContent").innerHTML = `
      <div class="card">
        <div class="card-head"><h3>Konaklama Geçmişim (${list.length})</h3></div>
        <div class="table-wrap">
          <table>
            <thead><tr><th>Konaklama ID</th><th>Oda</th><th>Giriş</th><th>Çıkış</th><th>Rezervasyon Durumu</th></tr></thead>
            <tbody>
              ${list.length ? list.map(k => `
                <tr>
                  <td>${k.id}</td>
                  <td>${esc(k.rezervasyon?.oda?.odaNumarasi)}</td>
                  <td>${fmtDateTime(k.gercekGiris)}</td>
                  <td>${fmtDateTime(k.gercekCikis)}</td>
                  <td>${badge(k.rezervasyon?.durum)}</td>
                </tr>`).join("") : `<tr><td colspan="5" class="empty">Geçmiş konaklamanız bulunamadı.</td></tr>`}
            </tbody>
          </table>
        </div>
      </div>`;
  },

  /* --- RESEPSIYON --- */
  async "r-bugun"() {
    const [bugun, odalar] = await Promise.all([
      api("/api/raporlar/bugun-giris-cikis"),
      api("/api/raporlar/oda-durum"),
    ]);
    const count = (d) => odalar.filter(o => o.durum === d).length;
    $("viewContent").innerHTML = `
      <div class="stats-grid">
        <div class="stat"><div class="k">Bugün Giriş/Çıkış</div><div class="v">${bugun.length}</div></div>
        <div class="stat"><div class="k">Boş Odalar</div><div class="v" style="color:var(--ok)">${count("BOS")}</div></div>
        <div class="stat"><div class="k">Dolu Odalar</div><div class="v" style="color:var(--primary)">${count("DOLU")}</div></div>
        <div class="stat"><div class="k">Temizlikte / Bakımda</div><div class="v" style="color:var(--warn)">${count("TEMIZLIKTE")} / ${count("BAKIMDA")}</div></div>
      </div>
      <div class="card">
        <div class="card-head"><h3>Bugün Giriş ve Çıkış Yapacaklar (vw_bugun_giris_cikis)</h3><button class="btn ghost sm" onclick="navigate('r-bugun')">Yenile</button></div>
        <div class="table-wrap">
          <table>
            <thead><tr><th>İşlem</th><th>Rez ID</th><th>Misafir</th><th>Oda</th><th>Giriş</th><th>Çıkış</th><th>Durum</th></tr></thead>
            <tbody>
              ${bugun.length ? bugun.map(x => `
                <tr>
                  <td>${badge(x.islem)}</td><td>${x.rezervasyon_id}</td>
                  <td>${esc(x.ad)} ${esc(x.soyad)}</td><td>${esc(x.oda_numarasi)}</td>
                  <td>${esc(x.giris_tarihi)}</td><td>${esc(x.cikis_tarihi)}</td><td>${badge(x.durum)}</td>
                </tr>`).join("") : `<tr><td colspan="7" class="empty">Bugün için planlı giriş veya çıkış yok.</td></tr>`}
            </tbody>
          </table>
        </div>
      </div>
      <div class="card">
        <div class="card-head"><h3>Oda Bazında Güncel Durum ve Son Temizlik (vw_oda_durum)</h3></div>
        <div class="table-wrap">
          <table>
            <thead><tr><th>Oda No</th><th>Kat</th><th>Oda Tipi</th><th>Durum</th><th>Son Temizlik</th></tr></thead>
            <tbody>
              ${odalar.map(o => `
                <tr>
                  <td><strong>${esc(o.oda_numarasi)}</strong></td><td>${o.kat}</td>
                  <td>${esc(o.oda_tipi)}</td><td>${badge(o.durum)}</td>
                  <td>${fmtDateTime(o.son_temizlik_tarihi)}</td>
                </tr>`).join("")}
            </tbody>
          </table>
        </div>
      </div>`;
  },

  async "r-misafir"() {
    const list = await api("/api/misafirler");
    $("viewContent").innerHTML = `
      <div class="card">
        <div class="card-head"><h3>Yeni Misafir Ekle</h3></div>
        <form class="grid-3" onsubmit="createMisafir(event)">
          <div class="field"><label>Ad</label><input id="mfAd" required /></div>
          <div class="field"><label>Soyad</label><input id="mfSoyad" required /></div>
          <div class="field"><label>TC / Pasaport No</label><input id="mfTc" required /></div>
          <div class="field"><label>Telefon</label><input id="mfTel" /></div>
          <div class="field"><label>E-posta</label><input id="mfMail" type="email" required /></div>
          <div class="field"><label>Doğum Tarihi</label><input id="mfDogum" type="date" /></div>
          <div class="form-row"><button type="submit" class="btn primary">Misafir Kaydet</button></div>
        </form>
      </div>
      <div class="card">
        <div class="card-head"><h3>Misafir Listesi (${list.length})</h3><button class="btn ghost sm" onclick="navigate('r-misafir')">Yenile</button></div>
        <div class="table-wrap">
          <table>
            <thead><tr><th>ID</th><th>Ad Soyad</th><th>TC / Pasaport</th><th>Telefon</th><th>E-posta</th><th>Doğum</th><th>İşlem</th></tr></thead>
            <tbody>
              ${list.map(m => `
                <tr>
                  <td>${m.id}</td><td>${esc(m.ad)} ${esc(m.soyad)}</td><td>${esc(m.tcPasaportNo)}</td>
                  <td>${esc(m.telefon || "—")}</td><td>${esc(m.email)}</td><td>${esc(m.dogumTarihi || "—")}</td>
                  <td><button class="btn danger sm" onclick="deleteItem('/api/misafirler/${m.id}','r-misafir')">Sil</button></td>
                </tr>`).join("")}
            </tbody>
          </table>
        </div>
      </div>`;
  },

  async "r-rez"() {
    const [list, misafirler, odalar] = await Promise.all([
      api("/api/rezervasyonlar"),
      api("/api/misafirler"),
      api("/api/odalar"),
    ]);
    $("viewContent").innerHTML = `
      <div class="card">
        <div class="card-head"><h3>Yeni Rezervasyon Oluştur</h3></div>
        <form class="form-row" onsubmit="createRez(event)">
          <div class="field grow"><label>Misafir</label>
            <select id="rzMisafir">${misafirler.map(m => `<option value="${m.id}">${m.id} — ${esc(m.ad)} ${esc(m.soyad)}</option>`).join("")}</select>
          </div>
          <div class="field grow"><label>Oda</label>
            <select id="rzOda">${odalar.map(o => `<option value="${o.id}">${esc(o.odaNumarasi)} (${esc(o.odaTipi?.ad)})</option>`).join("")}</select>
          </div>
          <div class="field"><label>Giriş</label><input id="rzGiris" type="date" required value="2027-02-10" /></div>
          <div class="field"><label>Çıkış</label><input id="rzCikis" type="date" required value="2027-02-14" /></div>
          <div class="field"><label>Kişi</label><input id="rzKisi" type="number" min="1" value="2" style="width:80px" required /></div>
          <button type="submit" class="btn primary">Oluştur</button>
        </form>
        <div id="rezMsg" class="alert hidden"></div>
      </div>
      <div class="card">
        <div class="card-head"><h3>Rezervasyonlar (${list.length})</h3><button class="btn ghost sm" onclick="navigate('r-rez')">Yenile</button></div>
        <div class="table-wrap">
          <table>
            <thead><tr><th>ID</th><th>Misafir</th><th>Oda</th><th>Giriş</th><th>Çıkış</th><th>Kişi</th><th>Durum</th><th>İşlemler</th></tr></thead>
            <tbody>
              ${[...list].reverse().slice(0, 60).map(r => `
                <tr>
                  <td>${r.id}</td>
                  <td>${esc(r.misafir?.ad)} ${esc(r.misafir?.soyad)}</td>
                  <td>${esc(r.oda?.odaNumarasi)}</td>
                  <td>${esc(r.girisTarihi)}</td>
                  <td>${esc(r.cikisTarihi)}</td>
                  <td>${r.kisiSayisi}</td>
                  <td>${badge(r.durum)}</td>
                  <td class="actions">
                    ${r.durum === "BEKLEMEDE" ? `<button class="btn success sm" onclick="putAction('/api/rezervasyonlar/${r.id}/onayla','r-rez','Onaylandı')">Onayla</button>` : ""}
                    ${["BEKLEMEDE", "ONAYLI"].includes(r.durum) ? `<button class="btn danger sm" onclick="putAction('/api/rezervasyonlar/${r.id}/iptal','r-rez','İptal edildi')">İptal</button>` : ""}
                  </td>
                </tr>`).join("")}
            </tbody>
          </table>
        </div>
        ${list.length > 60 ? `<div class="muted" style="font-size:12px">En güncel 60 kayıt gösteriliyor (toplam ${list.length}).</div>` : ""}
      </div>`;
  },

  async "r-konak"() {
    const [list, hizmetler] = await Promise.all([
      api("/api/konaklamalar"),
      api("/api/ek-hizmetler"),
    ]);
    const aktif = list.filter(k => !k.gercekCikis);
    $("viewContent").innerHTML = `
      <div class="grid-2">
        <div class="card">
          <div class="card-head"><h3>Check-in Yap (Trigger: Oda DOLU olur)</h3></div>
          <form class="form-row" onsubmit="doCheckIn(event)">
            <div class="field grow"><label>Rezervasyon ID</label><input id="ciRezId" type="number" required placeholder="Örn: 201" /></div>
            <button type="submit" class="btn primary">Check-in</button>
          </form>
        </div>
        <div class="card">
          <div class="card-head"><h3>Ek Hizmet Ekle</h3></div>
          <form class="form-row" onsubmit="addKonakHizmet(event)">
            <div class="field"><label>Konaklama ID</label><input id="khKonakId" type="number" required style="width:110px" /></div>
            <div class="field grow"><label>Hizmet</label>
              <select id="khHizmetId">${hizmetler.map(h => `<option value="${h.id}">${esc(h.hizmetAdi)} (${money(h.birimFiyat)})</option>`).join("")}</select>
            </div>
            <div class="field"><label>Adet</label><input id="khAdet" type="number" min="1" value="1" style="width:72px" required /></div>
            <button type="submit" class="btn primary">Ekle</button>
          </form>
        </div>
      </div>

      <div class="card">
        <div class="card-head"><h3>Hesap Özeti & Check-out (SP + TRANSACTION)</h3></div>
        <div class="form-row">
          <div class="field"><label>Konaklama ID</label><input id="coId" type="number" placeholder="Örn: 1" style="width:120px" /></div>
          <div class="field"><label>Ödeme Türü</label>
            <select id="coTur">
              <option value="KART">KART</option>
              <option value="NAKIT">NAKIT</option>
              <option value="GECERSIZ">GECERSIZ (ROLLBACK Testi)</option>
            </select>
          </div>
          <button type="button" class="btn ghost" onclick="calcToplam()">Toplam Hesapla (SP)</button>
          <button type="button" class="btn success" onclick="doCheckOut()">Check-out Yap</button>
        </div>
        <div id="coResult"></div>
      </div>

      <div class="card">
        <div class="card-head"><h3>Konaklamalar (Aktif: ${aktif.length} / Toplam: ${list.length})</h3><button class="btn ghost sm" onclick="navigate('r-konak')">Yenile</button></div>
        <div class="table-wrap">
          <table>
            <thead><tr><th>ID</th><th>Rez ID</th><th>Misafir</th><th>Oda</th><th>Gerçek Giriş</th><th>Gerçek Çıkış</th><th>Hızlı Seç</th></tr></thead>
            <tbody>
              ${[...list].reverse().slice(0, 40).map(k => `
                <tr>
                  <td>${k.id}</td><td>${k.rezervasyon?.id}</td>
                  <td>${esc(k.rezervasyon?.misafir?.ad)} ${esc(k.rezervasyon?.misafir?.soyad)}</td>
                  <td>${esc(k.rezervasyon?.oda?.odaNumarasi)}</td>
                  <td>${fmtDateTime(k.gercekGiris)}</td>
                  <td>${k.gercekCikis ? fmtDateTime(k.gercekCikis) : badge("AKTIF")}</td>
                  <td><button class="btn ghost sm" onclick="$('coId').value=${k.id};$('khKonakId').value=${k.id};calcToplam()">Seç</button></td>
                </tr>`).join("")}
            </tbody>
          </table>
        </div>
      </div>`;
  },

  async "r-odeme"() {
    const list = await api("/api/odemeler");
    const toplam = list.reduce((s, o) => s + Number(o.tutar || 0), 0);
    $("viewContent").innerHTML = `
      <div class="stats-grid">
        <div class="stat"><div class="k">Toplam Ödeme Adedi</div><div class="v">${list.length}</div></div>
        <div class="stat"><div class="k">Toplam Tahsilat</div><div class="v" style="color:var(--ok)">${money(toplam)}</div></div>
      </div>
      <div class="card">
        <div class="card-head"><h3>Ödeme Kayıtları</h3><button class="btn ghost sm" onclick="navigate('r-odeme')">Yenile</button></div>
        <div class="table-wrap">
          <table>
            <thead><tr><th>ID</th><th>Konaklama ID</th><th>Oda</th><th>Tutar</th><th>Ödeme Türü</th><th>Tarih</th></tr></thead>
            <tbody>
              ${[...list].reverse().map(o => `
                <tr>
                  <td>${o.id}</td><td>${o.konaklama?.id}</td>
                  <td>${esc(o.konaklama?.rezervasyon?.oda?.odaNumarasi)}</td>
                  <td><strong>${money(o.tutar)}</strong></td><td>${badge(o.odemeTuru)}</td>
                  <td>${fmtDateTime(o.tarih)}</td>
                </tr>`).join("")}
            </tbody>
          </table>
        </div>
      </div>`;
  },

  async "r-temizlik"() {
    const [list, odalar] = await Promise.all([
      api("/api/temizlik-kayitlari"),
      api("/api/odalar"),
    ]);
    let personelHtml = `<input id="tmPers" type="number" required value="4" style="width:100px" />`;
    if (state.rol === "YONETICI") {
      const personel = await api("/api/personel");
      personelHtml = `<select id="tmPers">${personel.map(p => `<option value="${p.id}">${esc(p.ad)} ${esc(p.soyad)} (${esc(p.gorev)})</option>`).join("")}</select>`;
    }
    $("viewContent").innerHTML = `
      <div class="card">
        <div class="card-head"><h3>Temizlik Kaydı Ekle</h3></div>
        <form class="form-row" onsubmit="createTemizlik(event)">
          <div class="field grow"><label>Oda</label>
            <select id="tmOda">${odalar.map(o => `<option value="${o.id}">${esc(o.odaNumarasi)} (${esc(o.durum)})</option>`).join("")}</select>
          </div>
          <div class="field grow"><label>Personel</label>${personelHtml}</div>
          <div class="field"><label>Durum</label>
            <select id="tmDurum"><option value="TAMAMLANDI">TAMAMLANDI</option><option value="BEKLIYOR">BEKLIYOR</option></select>
          </div>
          <button type="submit" class="btn primary">Kaydet</button>
        </form>
      </div>
      <div class="card">
        <div class="card-head"><h3>Temizlik Geçmişi (${list.length})</h3></div>
        <div class="table-wrap">
          <table>
            <thead><tr><th>ID</th><th>Oda</th><th>Personel</th><th>Tarih</th><th>Durum</th><th>İşlem</th></tr></thead>
            <tbody>
              ${[...list].reverse().map(t => `
                <tr>
                  <td>${t.id}</td><td>${esc(t.oda?.odaNumarasi)}</td>
                  <td>${esc(t.personel?.ad)} ${esc(t.personel?.soyad)}</td>
                  <td>${fmtDateTime(t.tarih)}</td><td>${badge(t.durum)}</td>
                  <td>${t.durum === "BEKLIYOR" ? `<button class="btn success sm" onclick="putAction('/api/temizlik-kayitlari/${t.id}/durum?durum=TAMAMLANDI','r-temizlik','Temizlik tamamlandı')">Tamamla</button>` : "—"}</td>
                </tr>`).join("")}
            </tbody>
          </table>
        </div>
      </div>`;
  },

  /* --- YONETICI --- */
  async "y-rapor"() {
    const yil = 2026;
    $("viewContent").innerHTML = `
      <div class="card">
        <div class="form-row">
          <div class="field"><label>Yıl</label><input id="rpYil" type="number" value="${yil}" style="width:110px" /></div>
          <button class="btn primary" onclick="loadYillikRapor()">12 Aylık Raporu Getir (SP)</button>
        </div>
      </div>
      <div id="raporOut"></div>`;
    await loadYillikRapor();
  },

  async "y-oda"() {
    const [list, tipler] = await Promise.all([api("/api/odalar"), api("/api/oda-tipleri")]);
    $("viewContent").innerHTML = `
      <div class="card">
        <div class="card-head"><h3>Yeni Oda Ekle</h3></div>
        <form class="form-row" onsubmit="createOda(event)">
          <div class="field"><label>Oda No</label><input id="odNo" required style="width:100px" /></div>
          <div class="field"><label>Kat</label><input id="odKat" type="number" required value="1" style="width:80px" /></div>
          <div class="field grow"><label>Oda Tipi</label>
            <select id="odTip">${tipler.map(t => `<option value="${t.id}">${esc(t.ad)}</option>`).join("")}</select>
          </div>
          <div class="field"><label>Durum</label>
            <select id="odDurum"><option value="BOS">BOS</option><option value="BAKIMDA">BAKIMDA</option><option value="TEMIZLIKTE">TEMIZLIKTE</option><option value="DOLU">DOLU</option></select>
          </div>
          <button type="submit" class="btn primary">Ekle</button>
        </form>
      </div>
      <div class="card">
        <div class="card-head"><h3>Odalar (${list.length})</h3></div>
        <div class="table-wrap">
          <table>
            <thead><tr><th>ID</th><th>Oda No</th><th>Kat</th><th>Tip</th><th>Durum</th><th>İşlem</th></tr></thead>
            <tbody>
              ${list.map(o => `
                <tr>
                  <td>${o.id}</td><td><strong>${esc(o.odaNumarasi)}</strong></td><td>${o.kat}</td>
                  <td>${esc(o.odaTipi?.ad)}</td><td>${badge(o.durum)}</td>
                  <td><button class="btn danger sm" onclick="deleteItem('/api/odalar/${o.id}','y-oda')">Sil</button></td>
                </tr>`).join("")}
            </tbody>
          </table>
        </div>
      </div>`;
  },

  async "y-odatip"() {
    const list = await api("/api/oda-tipleri");
    $("viewContent").innerHTML = `
      <div class="card">
        <div class="card-head"><h3>Yeni Oda Tipi Ekle</h3></div>
        <form class="form-row" onsubmit="createOdaTip(event)">
          <div class="field"><label>Ad</label><input id="otAd" required /></div>
          <div class="field grow"><label>Açıklama</label><input id="otAcik" /></div>
          <div class="field"><label>Kapasite</label><input id="otKap" type="number" min="1" value="2" style="width:90px" required /></div>
          <div class="field"><label>Temel Fiyat (₺)</label><input id="otFiyat" type="number" step="0.01" min="1" required style="width:130px" /></div>
          <button type="submit" class="btn primary">Ekle</button>
        </form>
      </div>
      <div class="card">
        <div class="card-head"><h3>Oda Tipleri (${list.length})</h3></div>
        <div class="table-wrap">
          <table>
            <thead><tr><th>ID</th><th>Ad</th><th>Açıklama</th><th>Kapasite</th><th>Temel Fiyat</th><th>İşlem</th></tr></thead>
            <tbody>
              ${list.map(t => `
                <tr>
                  <td>${t.id}</td><td><strong>${esc(t.ad)}</strong></td><td>${esc(t.aciklama || "—")}</td>
                  <td>${t.kapasite}</td><td>${money(t.temelFiyat)}</td>
                  <td><button class="btn danger sm" onclick="deleteItem('/api/oda-tipleri/${t.id}','y-odatip')">Sil</button></td>
                </tr>`).join("")}
            </tbody>
          </table>
        </div>
      </div>`;
  },

  async "y-sezon"() {
    const [list, tipler] = await Promise.all([api("/api/sezon-fiyatlari"), api("/api/oda-tipleri")]);
    $("viewContent").innerHTML = `
      <div class="card">
        <div class="card-head"><h3>Sezon Fiyatı Ekle</h3></div>
        <form class="form-row" onsubmit="createSezon(event)">
          <div class="field grow"><label>Oda Tipi</label>
            <select id="szTip">${tipler.map(t => `<option value="${t.id}">${esc(t.ad)}</option>`).join("")}</select>
          </div>
          <div class="field"><label>Başlangıç</label><input id="szBas" type="date" required /></div>
          <div class="field"><label>Bitiş</label><input id="szBit" type="date" required /></div>
          <div class="field"><label>Gecelik Fiyat (₺)</label><input id="szFiyat" type="number" step="0.01" min="1" required style="width:130px" /></div>
          <button type="submit" class="btn primary">Ekle</button>
        </form>
      </div>
      <div class="card">
        <div class="card-head"><h3>Sezon Fiyatları (${list.length})</h3></div>
        <div class="table-wrap">
          <table>
            <thead><tr><th>ID</th><th>Oda Tipi</th><th>Başlangıç</th><th>Bitiş</th><th>Gecelik Fiyat</th><th>İşlem</th></tr></thead>
            <tbody>
              ${list.map(s => `
                <tr>
                  <td>${s.id}</td><td>${esc(s.odaTipi?.ad)}</td><td>${esc(s.baslangicTarihi)}</td>
                  <td>${esc(s.bitisTarihi)}</td><td><strong>${money(s.gecelikFiyat)}</strong></td>
                  <td><button class="btn danger sm" onclick="deleteItem('/api/sezon-fiyatlari/${s.id}','y-sezon')">Sil</button></td>
                </tr>`).join("")}
            </tbody>
          </table>
        </div>
      </div>`;
  },

  async "y-hizmet"() {
    const list = await api("/api/ek-hizmetler");
    $("viewContent").innerHTML = `
      <div class="card">
        <div class="card-head"><h3>Ek Hizmet Ekle</h3></div>
        <form class="form-row" onsubmit="createHizmet(event)">
          <div class="field grow"><label>Hizmet Adı</label><input id="hzAd" required /></div>
          <div class="field"><label>Birim Fiyat (₺)</label><input id="hzFiyat" type="number" step="0.01" min="0" required style="width:140px" /></div>
          <button type="submit" class="btn primary">Ekle</button>
        </form>
      </div>
      <div class="card">
        <div class="card-head"><h3>Ek Hizmetler (${list.length})</h3></div>
        <div class="table-wrap">
          <table>
            <thead><tr><th>ID</th><th>Hizmet Adı</th><th>Birim Fiyat</th><th>İşlem</th></tr></thead>
            <tbody>
              ${list.map(h => `
                <tr>
                  <td>${h.id}</td><td>${esc(h.hizmetAdi)}</td><td><strong>${money(h.birimFiyat)}</strong></td>
                  <td><button class="btn danger sm" onclick="deleteItem('/api/ek-hizmetler/${h.id}','y-hizmet')">Sil</button></td>
                </tr>`).join("")}
            </tbody>
          </table>
        </div>
      </div>`;
  },

  async "y-personel"() {
    const list = await api("/api/personel");
    $("viewContent").innerHTML = `
      <div class="card">
        <div class="card-head"><h3>Yeni Personel Ekle</h3></div>
        <form class="form-row" onsubmit="createPersonel(event)">
          <div class="field"><label>Ad</label><input id="prAd" required /></div>
          <div class="field"><label>Soyad</label><input id="prSoyad" required /></div>
          <div class="field"><label>Görev</label>
            <select id="prGorev"><option value="RESEPSIYON">RESEPSIYON</option><option value="KAT_GOREVLISI">KAT_GOREVLISI</option><option value="YONETICI">YONETICI</option></select>
          </div>
          <div class="field"><label>İşe Giriş</label><input id="prTarih" type="date" required /></div>
          <button type="submit" class="btn primary">Ekle</button>
        </form>
      </div>
      <div class="card">
        <div class="card-head"><h3>Personel Listesi (${list.length})</h3></div>
        <div class="table-wrap">
          <table>
            <thead><tr><th>ID</th><th>Ad Soyad</th><th>Görev</th><th>İşe Giriş</th><th>İşlem</th></tr></thead>
            <tbody>
              ${list.map(p => `
                <tr>
                  <td>${p.id}</td><td>${esc(p.ad)} ${esc(p.soyad)}</td><td>${badge(p.gorev)}</td>
                  <td>${esc(p.iseGirisTarihi)}</td>
                  <td><button class="btn danger sm" onclick="deleteItem('/api/personel/${p.id}','y-personel')">Sil</button></td>
                </tr>`).join("")}
            </tbody>
          </table>
        </div>
      </div>`;
  },

  async "y-log"() {
    const list = await api("/api/loglar");
    $("viewContent").innerHTML = `
      <div class="card">
        <div class="card-head">
          <h3>islem_log (${list.length})</h3>
          <div class="actions">
            <select id="logFilter" onchange="filterLogs()" style="width:170px;height:32px">
              <option value="">Tüm Tablolar</option>
              <option value="rezervasyonlar">rezervasyonlar</option>
              <option value="odemeler">odemeler</option>
            </select>
            <button class="btn ghost sm" onclick="navigate('y-log')">Yenile</button>
          </div>
        </div>
        <div class="table-wrap">
          <table>
            <thead><tr><th>ID</th><th>Tablo</th><th>İşlem</th><th>Kayıt ID</th><th>Açıklama</th><th>Tarih</th></tr></thead>
            <tbody id="logBody">
              ${renderLogRows(list)}
            </tbody>
          </table>
        </div>
      </div>`;
  },
};

function renderLogRows(list) {
  return list.length ? list.map(l => `
    <tr>
      <td>${l.id}</td><td>${esc(l.tabloAdi)}</td><td>${badge(l.islemTuru)}</td>
      <td>${l.kayitId}</td><td>${esc(l.aciklama)}</td><td>${fmtDateTime(l.tarih)}</td>
    </tr>`).join("") : `<tr><td colspan="6" class="empty">Henüz log kaydı yok.</td></tr>`;
}

async function filterLogs() {
  const t = $("logFilter").value;
  const list = await api(t ? `/api/loglar?tabloAdi=${encodeURIComponent(t)}` : "/api/loglar");
  $("logBody").innerHTML = renderLogRows(list);
}

/* ==================== ACTIONS ==================== */
async function searchBosOdalar() {
  const giris = $("mbGiris").value;
  const cikis = $("mbCikis").value;
  const tip = $("mbTip").value;
  try {
    const q = `/api/odalar/bos?giris=${encodeURIComponent(giris)}&cikis=${encodeURIComponent(cikis)}${tip ? `&odaTipiId=${tip}` : ""}`;
    const list = await api(q);
    $("mbBody").innerHTML = list.length ? list.map(o => `
      <tr>
        <td><strong>${esc(o.oda_numarasi)}</strong></td><td>${o.kat}</td>
        <td>${esc(o.oda_tipi)}</td><td>${o.kapasite}</td><td>${money(o.temel_fiyat)}</td>
        <td><button class="btn primary sm" onclick="bookMyRoom(${o.id})">Rezerve Et</button></td>
      </tr>`).join("") : `<tr><td colspan="6" class="empty">Seçili tarihlerde boş oda bulunamadı.</td></tr>`;
  } catch (err) {
    toast(err.message, "err");
  }
}

async function bookMyRoom(odaId) {
  try {
    await api("/api/rezervasyonlar/benim", {
      method: "POST",
      body: {
        odaId,
        girisTarihi: $("mbGiris").value,
        cikisTarihi: $("mbCikis").value,
        kisiSayisi: Number($("mbKisi").value) || 1,
      },
    });
    toast("Rezervasyon oluşturuldu!");
    navigate("m-rez");
  } catch (err) {
    toast(err.message, "err");
  }
}

async function cancelMyRez(id) {
  try {
    await api(`/api/rezervasyonlar/${id}/benim-iptal`, { method: "PUT" });
    toast("Rezervasyon iptal edildi.");
    navigate("m-rez");
  } catch (err) {
    toast(err.message, "err");
  }
}

async function createMisafir(e) {
  e.preventDefault();
  try {
    await api("/api/misafirler", {
      method: "POST",
      body: {
        ad: $("mfAd").value.trim(),
        soyad: $("mfSoyad").value.trim(),
        tcPasaportNo: $("mfTc").value.trim(),
        telefon: $("mfTel").value.trim() || null,
        email: $("mfMail").value.trim(),
        dogumTarihi: $("mfDogum").value || null,
      },
    });
    toast("Misafir eklendi.");
    navigate("r-misafir");
  } catch (err) {
    toast(err.message, "err");
  }
}

async function createRez(e) {
  e.preventDefault();
  const msg = $("rezMsg");
  msg.className = "alert hidden";
  try {
    const r = await api("/api/rezervasyonlar", {
      method: "POST",
      body: {
        misafirId: Number($("rzMisafir").value),
        odaId: Number($("rzOda").value),
        girisTarihi: $("rzGiris").value,
        cikisTarihi: $("rzCikis").value,
        kisiSayisi: Number($("rzKisi").value),
      },
    });
    toast(`Rezervasyon #${r.id} oluşturuldu.`);
    navigate("r-rez");
  } catch (err) {
    msg.textContent = err.message;
    msg.className = "alert err";
    toast(err.message, "err");
  }
}

async function doCheckIn(e) {
  e.preventDefault();
  try {
    const k = await api("/api/konaklamalar/checkin", {
      method: "POST",
      body: { rezervasyonId: Number($("ciRezId").value) },
    });
    toast(`Check-in tamamlandı (#${k.id}). Oda DOLU olarak güncellendi.`);
    navigate("r-konak");
  } catch (err) {
    toast(err.message, "err");
  }
}

async function addKonakHizmet(e) {
  e.preventDefault();
  try {
    await api("/api/konaklama-hizmetleri", {
      method: "POST",
      body: {
        konaklamaId: Number($("khKonakId").value),
        ekHizmetId: Number($("khHizmetId").value),
        adet: Number($("khAdet").value),
      },
    });
    toast("Ek hizmet konaklama hesabına eklendi.");
  } catch (err) {
    toast(err.message, "err");
  }
}

async function calcToplam() {
  const id = Number($("coId").value);
  if (!id) return toast("Lütfen Konaklama ID girin.", "err");
  try {
    const d = await api(`/api/konaklamalar/${id}/toplam`);
    $("coResult").innerHTML = `
      <div class="result-box">
        <div class="kv-grid">
          <div class="kv"><span>Oda Ücreti (Sezon)</span><strong>${money(d.oda_ucreti)}</strong></div>
          <div class="kv"><span>İndirim (%${d.indirim_orani ?? 0})</span><strong>-${money(d.indirim_tutari)}</strong></div>
          <div class="kv"><span>Ek Hizmet Toplamı</span><strong>${money(d.ek_hizmet_toplami)}</strong></div>
          <div class="kv"><span>Genel Toplam</span><strong style="color:var(--primary)">${money(d.genel_toplam)}</strong></div>
        </div>
      </div>`;
  } catch (err) {
    $("coResult").innerHTML = `<div class="alert err">${esc(err.message)}</div>`;
  }
}

async function doCheckOut() {
  const id = Number($("coId").value);
  const odemeTuru = $("coTur").value;
  if (!id) return toast("Lütfen Konaklama ID girin.", "err");
  try {
    const d = await api(`/api/konaklamalar/${id}/checkout`, {
      method: "POST",
      body: { odemeTuru },
    });
    $("coResult").innerHTML = `
      <div class="alert ok">
        Check-out tamamlandı! Ödenen: <strong>${money(d.odenen_tutar)}</strong> (${esc(d.odeme_turu)}). Oda TEMIZLIKTE durumuna alındı.
      </div>`;
    toast("Check-out başarılı (COMMIT).");
  } catch (err) {
    $("coResult").innerHTML = `
      <div class="alert err">
        <strong>ROLLBACK Yapıldı:</strong> ${esc(err.message)}
      </div>`;
    toast("Check-out geri alındı (ROLLBACK).", "err");
  }
}

async function createTemizlik(e) {
  e.preventDefault();
  try {
    await api("/api/temizlik-kayitlari", {
      method: "POST",
      body: {
        odaId: Number($("tmOda").value),
        personelId: Number($("tmPers").value),
        durum: $("tmDurum").value,
      },
    });
    toast("Temizlik kaydı eklendi.");
    navigate("r-temizlik");
  } catch (err) { toast(err.message, "err"); }
}

async function createOda(e) {
  e.preventDefault();
  try {
    await api("/api/odalar", {
      method: "POST",
      body: {
        odaNumarasi: $("odNo").value.trim(),
        kat: Number($("odKat").value),
        odaTipiId: Number($("odTip").value),
        durum: $("odDurum").value,
      },
    });
    toast("Oda eklendi.");
    navigate("y-oda");
  } catch (err) { toast(err.message, "err"); }
}

async function createOdaTip(e) {
  e.preventDefault();
  try {
    await api("/api/oda-tipleri", {
      method: "POST",
      body: {
        ad: $("otAd").value.trim(),
        aciklama: $("otAcik").value.trim() || null,
        kapasite: Number($("otKap").value),
        temelFiyat: Number($("otFiyat").value),
      },
    });
    toast("Oda tipi eklendi.");
    navigate("y-odatip");
  } catch (err) { toast(err.message, "err"); }
}

async function createSezon(e) {
  e.preventDefault();
  try {
    await api("/api/sezon-fiyatlari", {
      method: "POST",
      body: {
        odaTipiId: Number($("szTip").value),
        baslangicTarihi: $("szBas").value,
        bitisTarihi: $("szBit").value,
        gecelikFiyat: Number($("szFiyat").value),
      },
    });
    toast("Sezon fiyatı eklendi.");
    navigate("y-sezon");
  } catch (err) { toast(err.message, "err"); }
}

async function createHizmet(e) {
  e.preventDefault();
  try {
    await api("/api/ek-hizmetler", {
      method: "POST",
      body: {
        hizmetAdi: $("hzAd").value.trim(),
        birimFiyat: Number($("hzFiyat").value),
      },
    });
    toast("Ek hizmet eklendi.");
    navigate("y-hizmet");
  } catch (err) { toast(err.message, "err"); }
}

async function createPersonel(e) {
  e.preventDefault();
  try {
    await api("/api/personel", {
      method: "POST",
      body: {
        ad: $("prAd").value.trim(),
        soyad: $("prSoyad").value.trim(),
        gorev: $("prGorev").value,
        iseGirisTarihi: $("prTarih").value,
      },
    });
    toast("Personel eklendi.");
    navigate("y-personel");
  } catch (err) { toast(err.message, "err"); }
}

async function putAction(path, backView, okMsg) {
  try {
    await api(path, { method: "PUT" });
    toast(okMsg || "Güncellendi.");
    navigate(backView);
  } catch (err) { toast(err.message, "err"); }
}

async function deleteItem(path, backView) {
  try {
    await api(path, { method: "DELETE" });
    toast("Kayıt silindi.");
    navigate(backView);
  } catch (err) { toast(err.message, "err"); }
}

/* ==================== RAPOR & GRAFIK (BONUS) ==================== */
async function loadYillikRapor() {
  const yil = Number($("rpYil").value) || 2026;
  const rows = await Promise.all(
    Array.from({ length: 12 }, (_, i) => api(`/api/raporlar/aylik?yil=${yil}&ay=${i + 1}`))
  );
  const topGelir = rows.reduce((s, r) => s + Number(r.aylik_gelir || 0), 0);
  const topGece = rows.reduce((s, r) => s + Number(r.dolu_oda_gecesi || 0), 0);
  const ortDol = rows.reduce((s, r) => s + Number(r.doluluk_yuzdesi || 0), 0) / 12;

  $("raporOut").innerHTML = `
    <div class="stats-grid">
      <div class="stat"><div class="k">Yıllık Toplam Gelir</div><div class="v" style="color:var(--ok)">${money(topGelir)}</div></div>
      <div class="stat"><div class="k">Toplam Dolu Oda Gecesi</div><div class="v">${topGece}</div></div>
      <div class="stat"><div class="k">Ortalama Doluluk</div><div class="v" style="color:var(--primary)">%${ortDol.toFixed(1)}</div></div>
    </div>
    <div class="grid-2">
      <div class="card">
        <div class="card-head"><h3>Aylık Doluluk Oranı (%) — ${yil}</h3></div>
        <div class="chart-box">${renderBarChart(rows.map(r => Number(r.doluluk_yuzdesi || 0)), "#2563eb", (v) => `%${v.toFixed(0)}`)}</div>
      </div>
      <div class="card">
        <div class="card-head"><h3>Aylık Gelir (₺) — ${yil}</h3></div>
        <div class="chart-box">${renderBarChart(rows.map(r => Number(r.aylik_gelir || 0)), "#059669", (v) => `${Math.round(v / 1000)}k`)}</div>
      </div>
    </div>
    <div class="card">
      <div class="card-head"><h3>Aylık Detay Tablosu (sp_aylik_doluluk_gelir_raporu)</h3></div>
      <div class="table-wrap">
        <table>
          <thead><tr><th>Ay</th><th>Toplam Oda</th><th>Dolu Oda Gecesi</th><th>Doluluk %</th><th>Aylık Gelir</th></tr></thead>
          <tbody>
            ${rows.map((r, i) => `
              <tr>
                <td><strong>${AYLAR[i]} ${yil}</strong></td>
                <td>${r.toplam_oda}</td>
                <td>${r.dolu_oda_gecesi}</td>
                <td>%${Number(r.doluluk_yuzdesi).toFixed(2)}</td>
                <td><strong>${money(r.aylik_gelir)}</strong></td>
              </tr>`).join("")}
          </tbody>
        </table>
      </div>
    </div>`;
}

function renderBarChart(values, color, labelFn) {
  const max = Math.max(...values, 1);
  const w = 620, h = 210, padL = 18, padR = 12, padT = 26, padB = 30;
  const chartW = w - padL - padR;
  const chartH = h - padT - padB;
  const slot = chartW / 12;
  const barW = slot * 0.62;

  const bars = values.map((v, i) => {
    const bh = Math.max(v > 0 ? 4 : 1, (v / max) * chartH);
    const x = padL + i * slot + (slot - barW) / 2;
    const y = padT + chartH - bh;
    const lbl = v > 0 ? labelFn(v) : "";
    return `
      <rect x="${x.toFixed(1)}" y="${y.toFixed(1)}" width="${barW.toFixed(1)}" height="${bh.toFixed(1)}" rx="5" fill="${color}" opacity="0.9">
        <title>${AYLAR[i]}: ${v}</title>
      </rect>
      <text x="${(x + barW / 2).toFixed(1)}" y="${(y - 6).toFixed(1)}" text-anchor="middle" font-size="10" fill="#475569">${lbl}</text>
      <text x="${(x + barW / 2).toFixed(1)}" y="${(h - 10).toFixed(1)}" text-anchor="middle" font-size="11" fill="#64748b">${AYLAR[i]}</text>`;
  }).join("");

  return `<svg class="chart-svg" viewBox="0 0 ${w} ${h}" role="img">
    <line x1="${padL}" y1="${padT + chartH}" x2="${w - padR}" y2="${padT + chartH}" stroke="#e2e8f0" stroke-width="1"/>
    ${bars}
  </svg>`;
}

/* ==================== INIT ==================== */
if (loadSession()) {
  enterApp();
}
