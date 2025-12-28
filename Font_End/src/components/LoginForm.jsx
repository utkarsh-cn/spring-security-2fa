import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import axiosClient from "../api/axiosClient";

export default function LoginForm() {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");
  const navigate = useNavigate();

  const containerStyle = {
    minHeight: "100vh",
    display: "flex",
    flexDirection: "column",
    justifyContent: "center",
    alignItems: "center",
    background: "linear-gradient(135deg, #1e293b, #0f172a)",
    fontFamily: "system-ui, -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif",
    color: "#e5e7eb",
  };

  const cardStyle = {
    width: "100%",
    maxWidth: "360px",
    padding: "32px 28px",
    borderRadius: "16px",
    backgroundColor: "rgba(15,23,42,0.9)",
    boxShadow: "0 20px 40px rgba(15,23,42,0.8)",
    border: "1px solid rgba(148,163,184,0.3)",
  };

  const headingStyle = {
    margin: "0 0 8px",
    fontSize: "24px",
    fontWeight: 600,
    textAlign: "center",
  };

  const subTextStyle = {
    margin: "0 0 24px",
    fontSize: "13px",
    color: "#9ca3af",
    textAlign: "center",
  };

  const inputStyle = {
    width: "100%",
    padding: "10px 12px",
    borderRadius: "8px",
    border: "1px solid #4b5563",
    backgroundColor: "#020617",
    color: "#e5e7eb",
    fontSize: "14px",
    outline: "none",
    boxSizing: "border-box",
    marginBottom: "12px",
  };

  const buttonStyle = {
    width: "100%",
    padding: "10px 14px",
    borderRadius: "8px",
    border: "none",
    background:
      "linear-gradient(135deg, #22c55e, #16a34a)",
    color: "white",
    fontSize: "15px",
    fontWeight: 600,
    cursor: "pointer",
    marginTop: "4px",
  };

  const footerTextStyle = {
    marginTop: "16px",
    fontSize: "13px",
    textAlign: "center",
    color: "#9ca3af",
  };

  const linkStyle = {
    color: "#38bdf8",
    textDecoration: "none",
    fontWeight: 500,
    marginLeft: "4px",
  };

  const errorStyle = {
    color: "#fca5a5",
    fontSize: "13px",
    marginBottom: "8px",
    textAlign: "center",
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");
    try {
      const res = await axiosClient.post("/api/auth/login", { email, password });
      console.log(res.data); // optional, for debugging

      // NOTE: backend sends `2faRequired`, not `twoFactorRequired`
      if (res.data["2faRequired"]) {
        navigate("/otp", { state: { userId: res.data.userId } });
      } else if (res.data.token) {
        localStorage.setItem("token", res.data.token);
        navigate("/home");
      }
    } catch {
      setError("Invalid email or password");
    }
  };

  return (
    <div style={containerStyle}>
      <div style={cardStyle}>
        <h2 style={headingStyle}>Login</h2>
        <p style={subTextStyle}>Sign in to continue to your dashboard</p>

        {error && <p style={errorStyle}>{error}</p>}

        <form onSubmit={handleSubmit}>
          <input
            placeholder="Email"
            value={email}
            onChange={e => setEmail(e.target.value)}
            required
            style={inputStyle}
          />
          <input
            placeholder="Password"
            type="password"
            value={password}
            onChange={e => setPassword(e.target.value)}
            required
            style={inputStyle}
          />
          <button type="submit" style={buttonStyle}>Login</button>
        </form>

        <p style={footerTextStyle}>
          Don't have an account?
          <Link to="/register" style={linkStyle}>Register here</Link>
        </p>
      </div>
    </div>
  );
}
