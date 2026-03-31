let userId = null;
let cartTotal = 0;
const API_BASE = 'http://localhost:8080';

async function apiCall(endpoint, options = {}) {
    try {
        const response = await fetch(`${API_BASE}${endpoint}`, {
            ...options,
            headers: { 'Content-Type': 'application/json' }
        });
        return await response.json();
    } catch (error) {
        console.error('API Error:', error);
        throw error;
    }
}

function showError(msg) {
    document.getElementById('authError').textContent = msg;
}

async function signup() {
    const email = document.getElementById('email').value;
    const password = document.getElementById('password').value;
    if (!email || !password) return showError('Please fill all fields');
    
    try {
        const user = await apiCall('/user/signup', {
            method: 'POST',
            body: JSON.stringify({ email, password })
        });
        alert('Signup successful! Please login.');
    } catch (error) {
        showError('Signup failed. Try again.');
    }
}

async function login() {
    const email = document.getElementById('email').value;
    const password = document.getElementById('password').value;
    if (!email || !password) return showError('Please fill all fields');
    
    try {
        const user = await apiCall('/user/login', {
            method: 'POST',
            body: JSON.stringify({ email, password })
        });
        if (user && user.id) {
            userId = user.id;
            document.getElementById('userInfo').textContent = `Welcome, ${user.email}`;
            document.getElementById('authBox').style.display = 'none';
            document.getElementById('app').style.display = 'block';
            loadFoods();
            loadCart();
        } else {
            showError('Invalid credentials');
        }
    } catch (error) {
        showError('Login failed. Check credentials.');
    }
}

function logout() {
    userId = null;
    document.getElementById('app').style.display = 'none';
    document.getElementById('authBox').style.display = 'flex';
    document.getElementById('email').value = '';
    document.getElementById('password').value = '';
    document.getElementById('authError').textContent = '';
}

async function loadFoods() {
    const foods = await apiCall('/foods');
    const foodList = document.getElementById('foodList');
    foodList.innerHTML = foods.map(food => `
        <div class="food-card">
            <h3>${food.name}</h3>
            <p>$${food.price.toFixed(2)}</p>
            <p>Stock: ${food.quantity}</p>
            <button class="btn-add" onclick="addToCart(${food.id}, ${food.price})">Add to Cart</button>
        </div>
    `).join('');
}

async function addToCart(foodId, price) {
    if (!userId) return alert('Please login first');
    await apiCall('/cart', {
        method: 'POST',
        body: JSON.stringify({ userId, foodId, quantity: 1 })
    });
    cartTotal += price;
    document.getElementById('total').textContent = cartTotal.toFixed(2);
    loadCart();
    alert('Added to cart!');
}

async function loadCart() {
    if (!userId) return;
    const cart = await apiCall(`/cart/${userId}`);
    const cartList = document.getElementById('cartList');
    cartList.innerHTML = cart.map(item => `
        <div>Food ID: ${item.foodId} - Qty: ${item.quantity}</div>
    `).join('') || '<p>Your cart is empty</p>';
}

async function placeOrder() {
    if (!userId || cartTotal === 0) return alert('Cart is empty');
    try {
        const order = await apiCall(`/orders/${userId}`, { method: 'POST' });
        document.getElementById('statusSection').style.display = 'block';
        document.getElementById('statusMsg').innerHTML = `<p>Order #${order.id} confirmed! Total: $${order.total}</p>`;
        cartTotal = 0;
        document.getElementById('total').textContent = '0';
        loadFoods();
        loadCart();
    } catch (error) {
        alert('Order failed. Try again.');
    }
}

function clearStatus() {
    document.getElementById('statusSection').style.display = 'none';
}

// Enter key support for login/signup
document.addEventListener('keypress', (e) => {
    if (e.key === 'Enter') {
        const authBox = document.getElementById('authBox');
        if (authBox.style.display !== 'none') login();
    }
});