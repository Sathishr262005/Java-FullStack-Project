import React, { useEffect, useState } from "react";
import axios from "axios";

function MobileList() {

  const [mobiles, setMobiles] = useState([]);

  // Get mobiles
  const getMobiles = () => {
    axios.get("http://localhost:8080/api/mobiles")
      .then(response => {
        setMobiles(response.data);
      })
      .catch(error => {
        console.log(error);
      });
  };

  useEffect(() => {
    getMobiles();
  }, []);

  // Delete mobile
  const deleteMobile = (id) => {
    axios.delete(`http://localhost:8080/api/mobiles/${id}`)
      .then(() => {
        alert("Mobile Deleted Successfully");
        getMobiles();
      })
      .catch(error => {
        console.log(error);
      });
  };

  const [editMobileData, setEditMobileData] = useState(null);

    const editMobile = (mobile) => {
    setEditMobileData(mobile);
    };

    const updateMobile = () => {
    axios.put(`http://localhost:8080/api/mobiles/${editMobileData.id}`, editMobileData)
    .then(() => {
      alert("Mobile Updated Successfully");
      setEditMobileData(null);
      getMobiles();
    })
    .catch(error => {
      console.log(error);
    });
};

  const [search, setSearch] = useState("");

  const totalStock = mobiles.reduce(
  (sum, mobile) => sum + mobile.quantity,0);

  const totalProfit = mobiles.reduce(
  (sum, mobile) =>
    sum + (mobile.sellingPrice - mobile.purchasePrice) * mobile.quantity,0);

  return (
    <div>
      <h2>Mobile List</h2>

      <p>Total Mobiles: {mobiles.length}</p>

        {editMobileData && (
    <div>
      <h3>Edit Mobile</h3>

      <input
        type="text"
        value={editMobileData.mobileName}
        onChange={(e) =>
          setEditMobileData({ ...editMobileData, mobileName: e.target.value })
        }
      /><br /><br />

      <input
        type="text"
        value={editMobileData.brand}
        onChange={(e) =>
          setEditMobileData({ ...editMobileData, brand: e.target.value })
        }
      /><br /><br />

      <button onClick={updateMobile}>Update Mobile</button>
    </div>
  )}

    <input
      type="text"
      placeholder="Search Mobile..."
      value={search}
      onChange={(e) => setSearch(e.target.value)}
    />

      <table border="1">
        <thead>
          <tr>
            <th>ID</th>
            <th>Image</th>
            <th>Mobile Name</th>
            <th>Brand</th>
            <th>Price</th>
            <th>Quantity</th>
            <th>Edit</th>
            <th>Delete</th>
          </tr>
        </thead>

        <tbody>
          {mobiles.filter(mobile =>
                mobile.mobileName.toLowerCase().includes(search.toLowerCase()
              ))
            .map(mobile => (
            <tr key={mobile.id}>
              <td>{mobile.id}</td>
              <td>
                <img src={mobile.imageUrl} width="60" alt="mobile" />
              </td> 
              <td>{mobile.mobileName}</td>
              <td>{mobile.brand}</td>
              <td>{mobile.sellingPrice}</td>
              <td>{mobile.quantity}</td>
              <td>
                <button onClick={() => editMobile(mobile)}>
                    Edit
                </button>
                </td>

                <td>
                <button onClick={() => deleteMobile(mobile.id)}>
                    Delete
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default MobileList;