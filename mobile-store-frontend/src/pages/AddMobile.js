import React, { useState } from "react";
import axios from "axios";

function AddMobile() {

  const [mobile, setMobile] = useState({
    mobileName: "",
    brand: "",
    ram: "",
    storage: "",
    purchasePrice: "",
    sellingPrice: "",
    quantity: "",
    imageUrl: ""
  });

  const handleChange = (e) => {
    setMobile({
      ...mobile,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = (e) => {
    e.preventDefault();

    axios.post("http://localhost:8080/api/mobiles", mobile)
      .then(() => {
        alert("Mobile Added Successfully");
      })
      .catch(error => {
        console.log(error);
      });
  };

  return (
    <div>
      <h2>Add Mobile</h2>

      <form onSubmit={handleSubmit}>

        <input type="text" name="mobileName" placeholder="Mobile Name" onChange={handleChange} /><br /><br />
        <input type="text" name="brand" placeholder="Brand" onChange={handleChange} /><br /><br />
        <input type="text" name="ram" placeholder="RAM (8GB, 12GB)" onChange={handleChange} /><br /><br />
        <input type="text" name="storage" placeholder="Storage (128GB, 256GB)" onChange={handleChange} /><br /><br />
        <input type="number" name="purchasePrice" placeholder="Purchase Price" onChange={handleChange} /><br /><br />
        <input type="number" name="sellingPrice" placeholder="Selling Price" onChange={handleChange} /><br /><br />
        <input type="number" name="quantity" placeholder="Quantity" onChange={handleChange} /><br /><br />
        <input type="text" name="imageUrl" placeholder="Image URL" onChange={handleChange} /><br /><br />

        <button type="submit">Add Mobile</button>

      </form>
    </div>
  );
}

export default AddMobile;