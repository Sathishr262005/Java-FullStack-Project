import React from "react";

function Navbar({ setIsLoggedIn }) {

  const handleLogout = () => {
    setIsLoggedIn(false);
  };

  return (
    <div style={{
      background: "#2c3e50",
      padding: "15px",
      color: "white",
      display: "flex",
      justifyContent: "space-between"
    }}>
      <h2>Mobile Store Admin Panel</h2>

      <button onClick={handleLogout} style={{
        background: "red",
        color: "white",
        border: "none",
        padding: "8px 15px",
        cursor: "pointer"
      }}>
        Logout
      </button>
    </div>
  );
}

export default Navbar;