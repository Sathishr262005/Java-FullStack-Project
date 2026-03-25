import React, { useState } from "react";

import axios from "axios";

const handleLogin = () => {
    axios.post("http://localhost:8080/api/login", {
        username: username,
        password: password
    })
    .then(response => {
        if (response.data != null) {
        setIsLoggedIn(true);
        } else {
        alert("Invalid Username or Password");
        }
    })
    .catch(error => console.log(error));
    };

  return (
    <div style={{ textAlign: "center", marginTop: "100px" }}>
      <h2>Admin Login</h2>

      <input
        type="text"
        placeholder="Enter Username"
        onChange={(e) => setUsername(e.target.value)}
      /><br /><br />

      <input
        type="password"
        placeholder="Enter Password"
        onChange={(e) => setPassword(e.target.value)}
      /><br /><br />

      <button onClick={handleLogin}>Login</button>
    </div>
  );
}

export default Login;