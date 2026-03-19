import React from "react";

function ProductList({ products, deleteProduct }) {
  if (products.length === 0) return <p>No products added yet.</p>;

  return (
    <ul>
      {products.map((p) => (
        <li key={p.id}>
          {p.name} - ${p.price} 
          <button onClick={() => deleteProduct(p.id)} style={{ marginLeft: "10px" }}>Delete</button>
        </li>
      ))}
    </ul>
  );
}

export default ProductList;