const productList = document.getElementById("productList");

// Load all products from backend
async function loadProducts() {
  productList.innerHTML = ''; // Clear the list
  try {
    const response = await fetch("http://localhost:8080/products");
    const products = await response.json();

    products.forEach(product => {
      const li = document.createElement("li");
      li.textContent = `${product.name} - Qty: ${product.quantity}, Price: $${product.price}`;
      productList.appendChild(li);
    });
  } catch (error) {
    console.error("Error loading products:", error);
  }
}

// Add a new product
async function addProduct() {
  const name = document.getElementById("name").value;
  const quantity = Number(document.getElementById("stock").value);
  const price = Number(document.getElementById("price").value);

  if (!name || !quantity || !price) {
    alert("Please enter name, stock, and price");
    return;
  }

  const product = { name, quantity, price };

  try {
    const response = await fetch("http://localhost:8080/products", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(product)
    });

    const newProduct = await response.json();

    // Add to the frontend list immediately
    const li = document.createElement("li");
    li.textContent = `${newProduct.name} - Qty: ${newProduct.quantity}, Price: $${newProduct.price}`;
    productList.appendChild(li);

    // Clear input fields
    document.getElementById("name").value = '';
    document.getElementById("stock").value = '';
    document.getElementById("price").value = '';

  } catch (error) {
    console.error("Error adding product:", error);
  }
}
