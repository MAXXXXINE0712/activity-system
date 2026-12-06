async function requestJson(url, options = {}) {
  const response = await fetch(url, {
    ...options,
    headers: { "Content-Type": "application/json", ...(options.headers || {}) }
  });
  let body = null;
  try { body = await response.json(); } catch (error) { body = null; }
  if (!response.ok || (body && Number(body.code) >= 400)) {
    throw new Error((body && body.msg) || "请求失败");
  }
  return body;
}
function pad(n) { return String(n).padStart(2, "0"); }
function formatTime(value) {
  if (!value) return "—";
  if (Array.isArray(value)) {
    const [y, m, d, h = 0, mi = 0] = value;
    return y + "-" + pad(m) + "-" + pad(d) + " " + pad(h) + ":" + pad(mi);
  }
  return String(value).replace("T", " ").slice(0, 16);
}
function toDateTimeInput(value) {
  if (!value) return "";
  if (Array.isArray(value)) {
    const [y, m, d, h = 0, mi = 0] = value;
    return y + "-" + pad(m) + "-" + pad(d) + "T" + pad(h) + ":" + pad(mi);
  }
  return String(value).slice(0, 16);
}
function withSeconds(value) {
  if (!value) return null;
  return value.length === 16 ? value + ":00" : value;
}
function queryValue(name) {
  return new URLSearchParams(location.search).get(name);
}
function showMessage(element, text, isError) {
  element.textContent = text || "";
  element.className = "msg" + (isError ? " error" : "");
  element.style.display = text ? "block" : "none";
}
function drawQr(element, text) {
  element.innerHTML = "";
  if (!text || typeof QRCode === "undefined") return;
  new QRCode(element, { text: text, width: 180, height: 180 });
}