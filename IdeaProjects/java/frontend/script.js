const API = 'http://localhost:8081/api/customers';

function showTab(t) {
    document.querySelectorAll('.tab-content').forEach(e => e.classList.remove('active'));
    document.querySelectorAll('.tab-btn').forEach(e => e.classList.remove('active'));
    document.getElementById(t).classList.add('active');
    event.target.classList.add('active');
}

function msg(id, text, type) {
    const el = document.getElementById(id);
    el.textContent = text;
    el.className = `message ${type}`;
}

async function registerCustomer() {
    const name = document.getElementById('regName').value.trim();
    const email = document.getElementById('regEmail').value.trim();
    const phone = document.getElementById('regPhone').value.trim();
    if (!name || !email) { msg('regMsg', '❌ Name and Email required', 'error'); return; }
    try {
        const res = await fetch(API, { method: 'POST', headers: {'Content-Type': 'application/json'}, body: JSON.stringify({name, email, phone}) });
        const data = await res.json();
        if (res.ok) {
            msg('regMsg', `✅ Customer registered! ID: ${data.id}`, 'success');
            document.getElementById('regName').value = '';
            document.getElementById('regEmail').value = '';
            document.getElementById('regPhone').value = '';
        } else msg('regMsg', `❌ ${data.error}`, 'error');
    } catch (e) { msg('regMsg', `❌ ${e.message}`, 'error'); }
}

async function addSpend() {
    const id = document.getElementById('spendId').value;
    const amt = parseFloat(document.getElementById('spendAmt').value);
    if (!id || !amt || amt <= 0) { msg('spendMsg', '❌ Valid ID and Amount required', 'error'); return; }
    try {
        const res = await fetch(`${API}/${id}/spend`, { method: 'POST', headers: {'Content-Type': 'application/json'}, body: JSON.stringify({amount: amt}) });
        const data = await res.json();
        if (res.ok) {
            msg('spendMsg', `✅ Points added! Earned: ${data.pointsEarned}, Total: ${data.totalPoints}`, 'success');
            document.getElementById('spendId').value = '';
            document.getElementById('spendAmt').value = '';
        } else msg('spendMsg', `❌ ${data.error}`, 'error');
    } catch (e) { msg('spendMsg', `❌ ${e.message}`, 'error'); }
}

async function addBonus() {
    const id = document.getElementById('bonusId').value;
    const pts = parseFloat(document.getElementById('bonusPts').value);
    if (!id || !pts || pts <= 0) { msg('bonusMsg', '❌ Valid ID and Points required', 'error'); return; }
    try {
        const res = await fetch(`${API}/${id}/bonus`, { method: 'POST', headers: {'Content-Type': 'application/json'}, body: JSON.stringify({points: pts}) });
        const data = await res.json();
        if (res.ok) {
            msg('bonusMsg', `✅ Bonus added! Total: ${data.totalPoints}`, 'success');
            document.getElementById('bonusId').value = '';
            document.getElementById('bonusPts').value = '';
        } else msg('bonusMsg', `❌ ${data.error}`, 'error');
    } catch (e) { msg('bonusMsg', `❌ ${e.message}`, 'error'); }
}

async function redeemPoints() {
    const id = document.getElementById('redeemId').value;
    const pts = parseFloat(document.getElementById('redeemPts').value);
    if (!id || !pts || pts <= 0) { msg('redeemMsg', '❌ Valid ID and Points required', 'error'); return; }
    try {
        const res = await fetch(`${API}/${id}/redeem`, { method: 'POST', headers: {'Content-Type': 'application/json'}, body: JSON.stringify({points: pts}) });
        const data = await res.json();
        if (res.ok) {
            msg('redeemMsg', `✅ Redeemed! Remaining: ${data.remainingPoints}`, 'success');
            document.getElementById('redeemId').value = '';
            document.getElementById('redeemPts').value = '';
        } else msg('redeemMsg', `❌ ${data.error}`, 'error');
    } catch (e) { msg('redeemMsg', `❌ ${e.message}`, 'error'); }
}

async function viewAllCustomers() {
    try {
        const res = await fetch(API);
        const custs = await res.json();
        let html = '';
        if (custs.length === 0) html = '<p style="text-align:center; color:#999;">No customers</p>';
        else custs.forEach(c => { html += `<div class="customer-card"><h3>${c.name}</h3><p>ID: ${c.id}</p><p>Email: ${c.email}</p><p>Phone: ${c.phone || 'N/A'}</p><div class="points">⭐ ${c.totalPoints} points</div></div>`; });
        document.getElementById('custList').innerHTML = html;
    } catch (e) { document.getElementById('custList').innerHTML = `<p style="color:red;">Error: ${e.message}</p>`; }
}

async function getCustomerSummary() {
    const id = document.getElementById('summaryId').value;
    if (!id) { msg('summaryMsg', '❌ Customer ID required', 'error'); return; }
    try {
        const res = await fetch(`${API}/${id}/summary`);
        const data = await res.json();
        if (res.ok) {
            const html = `<div style="background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; padding: 30px; border-radius: 8px; margin-top: 20px;"><h3>📊 Customer Summary</h3><p><strong>Name:</strong> ${data.name}</p><p><strong>Email:</strong> ${data.email}</p><p><strong>Total Points:</strong> ⭐ ${data.totalPoints}</p><p><strong>Member Since:</strong> ${new Date(data.registrationDate).toLocaleDateString()}</p></div>`;
            document.getElementById('summaryMsg').innerHTML = html;
            document.getElementById('summaryMsg').className = 'message';
            document.getElementById('summaryMsg').style.display = 'block';
        } else msg('summaryMsg', `❌ ${data.error}`, 'error');
    } catch (e) { msg('summaryMsg', `❌ ${e.message}`, 'error'); }
}

