import  { useState } from 'react';
import _axios from '../axiosInstance'; // Axios instanca
import {useNavigate} from "react-router-dom";
import {jwtDecode} from "jwt-decode";


const LoginEkran = () => {
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');
    const navigate = useNavigate();


    const login = async (e) => {
        e.preventDefault();
        try {
            const response = await _axios.post('api/users/login', {
                email,
                password,
            });
            const token = response.data.jwt;
            sessionStorage.setItem("jwt", token);

            const decoded = jwtDecode(token);

            const userName = decoded.name || decoded.sub;
            sessionStorage.setItem("userName", userName);


            if (decoded.role === "ADMIN") navigate("/users");
            else if (decoded.role === "EVENT_CREATOR") navigate("/creator");
            else navigate("/");
        } catch (error) {
            console.log(error);
            alert("Neispravan e-mail ili lozinka");
        }

    };
    return (
        <div className="container d-flex justify-content-center align-items-center vh-100">
            <div className="col-md-4">
                <div className="card p-4 shadow">
                    <h2 className="text-center mb-4">Prijava na sistem</h2>
                    <form onSubmit={login}>
                        <div className="mb-3">
                            <input
                                type="text"
                                className="form-control"
                                placeholder="Unesite email"
                                value={email}
                                onChange={(e) => setEmail(e.target.value)}
                                required
                            />
                        </div>

                        <div className="mb-3">
                            <input
                                type="password"
                                className="form-control"
                                placeholder="Unesite lozinku"
                                value={password}
                                onChange={(e) => setPassword(e.target.value)}
                                required
                            />
                        </div>

                        <button type="submit" className="btn btn-primary w-100">Prijavi se</button>
                    </form>
                </div>
        </div>
        </div>
    );
};

export default LoginEkran;
