const result = document.getElementById('result');
function showAlert() { alert('Welcome to Web Technologies Lab!'); }
function showPrompt() { const name = prompt('Enter your name:'); result.textContent = name === null ? 'Cancelled' : 'Hello, ' + name; }
function showConfirm() { result.textContent = confirm('Do you want to continue?') ? 'OK selected' : 'Cancel selected'; }
