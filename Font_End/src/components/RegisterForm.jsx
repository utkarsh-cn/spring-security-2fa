import { useState } from "react";
import { useNavigate } from "react-router-dom";
import axiosClient from "../api/axiosClient";

export default function RegisterForm() {
  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [message, setMessage] = useState("");
  const [error, setError] = useState("");
  const navigate = useNavigate();

  const containerStyle = {
    maxWidth: "350px",
    margin: "60px auto",
    padding: "30px",
    boxShadow: "0 8px 32px rgba(0,0,0,0.18)",
    borderRadius: "12px",
    textAlign: "center",
    background: "#f9f9ff"
  };

  const inputStyle = {
    margin: "10px 0",
    width: "95%",
    padding: "10px",
    borderRadius: "6px",
    border: "1px solid #bfc4ce",
    fontSize: "15px"
  };

  const buttonStyle = {
    padding: "10px 20px",
    margin: "18px 0 0 0",
    width: "100%",
    background: "#3578e5",
    color: "#fff",
    border: "none",
    borderRadius: "6px",
    fontWeight: "600",
    fontSize: "16px",
    cursor: "pointer"
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");
    setMessage("");
    try {
      const res = await axiosClient.post("/api/auth/register", {
        name,
        email,
        password,
      });
      setMessage(res.data);
      setTimeout(() => navigate("/login"), 1500);
    } catch (err) {
      if (err.response?.data) {
        setError(err.response.data);
      } else if (err.message) {
        setError(err.message);
      } else {
        setError("Registration failed");
      }
    }
  };

  return (
    <div style={containerStyle}>
      <h2>Register</h2>
      {message && <p style={{ color: "green" }}>{message}</p>}
      {error && <p style={{ color: "red" }}>{error}</p>}
      <form onSubmit={handleSubmit}>
        <input
          placeholder="Name"
          value={name}
          onChange={(e) => setName(e.target.value)}
          required
          style={inputStyle}
        /><br />
        <input
          placeholder="Email"
          type="email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          required
          style={inputStyle}
        /><br />
        <input
          placeholder="Password"
          type="password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          required
          style={inputStyle}
        /><br />
        <button type="submit" style={buttonStyle}>
          Register
        </button>
      </form>
    </div>
  );
}
