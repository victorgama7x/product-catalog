async function loadProducts(page = 0) {
  const response = await fetch(`/api/v1/product?page=${page}`);
  const data = await response.json();

  const table = document.getElementById("product-table");
  const pageInfo = document.getElementById("page-info");

  table.innerHTML = "";

  data.content.forEach((product) => {
    const row = document.createElement("tr");
    row.innerHTML = `
      <td>${product.name}</td>
      <td>R$ ${product.price}</td>
    `;
    table.appendChild(row);
  });

  pageInfo.textContent = `Página ${data.page + 1} de ${data.totalPages}`;

  document.getElementById("prev-btn").disabled = data.page === 0;
  document.getElementById("next-btn").disabled =
    data.page >= data.totalPages - 1;

  currentPage = data.page;
}
