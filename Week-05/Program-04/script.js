function linearSearch(items, target) {
  for (let i = 0; i < items.length; i++) if (items[i] === target) return i;
  return -1;
}
document.getElementById('form').addEventListener('submit', event => {
  event.preventDefault();
  const parts = document.getElementById('items').value.split(',').map(s => s.trim());
  const target = Number(document.getElementById('target').value);
  const result = document.getElementById('result');
  const trace = document.getElementById('trace'); trace.replaceChildren();
  if (!parts.every(s => /^-?\d+$/.test(s) && Number.isSafeInteger(Number(s))) || !document.getElementById('target').value || !Number.isSafeInteger(target)) { result.textContent = 'Enter valid integers.'; return; }
  const items = parts.map(Number);
  const index = linearSearch(items, target);
  const h = document.createElement('h2'); h.textContent = 'Comparison trace'; trace.append(h);
  const list = document.createElement('ol'); trace.append(list);
  for (let i = 0; i < items.length && (index < 0 || i <= index); i++) {
    const li = document.createElement('li'); li.textContent = `Index ${i}: ${items[i]} ${items[i] === target ? '=' : '≠'} ${target}`; list.append(li);
  }
  result.textContent = index < 0 ? 'Not found' : `Found at index ${index} (position ${index + 1})`;
});
