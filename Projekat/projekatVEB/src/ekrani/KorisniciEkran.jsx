import _axios from "../axiosInstance.js";
import {Button, Table} from "react-bootstrap";
import { useState, useEffect } from "react";
const KorisniciEkran = () => {
    const [users, setUsers] = useState([]);
    const [newEmail, setNewEmail] = useState("");
    const [newPassword, setNewPassword] = useState("");
    const [newIme, setNewIme] = useState("");
    const [newPrezime, setNewPrezime] = useState("");
    const [newTip, setNewTip] = useState("EVENT_CREATOR");
    const [azuriraniUser, setAzuriraniUser] = useState(null);
    const [page, setPage] = useState(1);
    const fetchUsers = async () =>{
        try {
            const token = sessionStorage.getItem("jwt");
            const res = await _axios.get(`/api/users?page=${page}`, {
                headers: {Authorization: `Bearer ${token}`},
            });
            setUsers(res.data);
        } catch (e) {
            console.error(e);
        }
    }
    const setUserStatus = async (userId,isActive) => {
        try {
            const jwt = sessionStorage.getItem("jwt");
            const res = await _axios.put(`/api/users/${userId}/status?active=${isActive}`, {},
            { headers: { Authorization: `Bearer ${jwt}` } }
        );
            const updateUser = res.data;
            setUsers(prev => prev.map(u => u.id === updateUser.id ? updateUser : u));
        }
        catch (e) {
            console.log(e);

        }

    }
    const addUser = async(event)=>{
        event.preventDefault();
        try {
            const jwt = sessionStorage.getItem("jwt");
            await _axios.post(
                '/api/users/create',
                {
                    email:newEmail,
                    password:newPassword,
                    ime:newIme,
                    prezime:newPrezime,
                    role:newTip
                },
                {
                    headers: { Authorization:  `Bearer ${jwt}` }
                });
            setNewEmail('');
            setNewPassword('');
            setNewIme('');
            setNewPrezime('');
            setNewTip('EVENT_CREATOR');
            fetchUsers();
        }
        catch (e) {
            console.log(e);
        }
    };


    const editing = (user) =>{
        setAzuriraniUser({...user});


    };
    const izmenaKorisnika = (e) =>{
        const{name, value} = e.target;
        setAzuriraniUser({
            ...azuriraniUser,
            [name] : value
        });
    };
    const sacuvajIzmene = async () => {
        try {
            const jwt = sessionStorage.getItem("jwt");
            const payload = {
                id: azuriraniUser.id,
                email: azuriraniUser.email,
                ime: azuriraniUser.ime,
                prezime: azuriraniUser.prezime,
                tip: azuriraniUser.tip,
                status: azuriraniUser.status ?? 1,
                lozinkaHash: azuriraniUser.lozinkaHash || "",
            };

            await _axios.put(`/api/users/${azuriraniUser.id}`, payload, {
                headers: { Authorization: `Bearer ${jwt}` },
            });

            setAzuriraniUser(null);
            fetchUsers();
        } catch (error) {
            console.log(error);
        }
    };
    useEffect(() => {
        fetchUsers();
    }, [page]);
    return (
        <div className="container my-4">
            <h2>Svi korisnici</h2>
            <form onSubmit={addUser}>
                <div className="mb-2">
                    <input
                        type="text"
                        placeholder="Email"
                        className="form-control"
                        value={newEmail}
                        onChange={(e) => setNewEmail(e.target.value)}
                        required
                    />
                </div>
                <div className="mb-2">
                    <input
                        type="password"
                        placeholder="Lozinka"
                        className="form-control"
                        value={newPassword}
                        onChange={(e) => setNewPassword(e.target.value)}
                        required
                    />
                </div>
                <div className="mb-2">
                    <input
                        type="text"
                        placeholder="Ime"
                        className="form-control"
                        value={newIme}
                        onChange={(e) => setNewIme(e.target.value)}
                        required
                    />
                </div>
                <div className="mb-2">
                    <input
                        type="text"
                        placeholder="Prezime"
                        className="form-control"
                        value={newPrezime}
                        onChange={(e) => setNewPrezime(e.target.value)}
                        required
                    />
                </div>
                <div className="mb-3">
                    <select
                        className="form-select"
                        value={newTip}
                        onChange={(e) => setNewTip(e.target.value)}
                        required
                    >
                        <option value="ADMIN">ADMIN</option>
                        <option value ="EVENT_CREATOR">EVENT_CREATOR</option>
                    </select>
                </div>
                <button type="submit" className="btn btn-primary w-100">Dodaj korisnika</button>
            </form>
            <Table border="1"
                   cellPadding="5"
                   style={{ margin: "20px auto", textAlign: "center" }}>
                <thead>
                <tr>
                    <th>Ime</th>
                    <th>Prezime</th>
                    <th>Email</th>
                    <th>Tip</th>
                    <th>Akcije</th>
                    <th>Status</th>
                </tr>
                </thead>
                <tbody>
                {users.map((u) => (
                    <tr key={u.id}>
                        <td>
                            {azuriraniUser?.id === u.id ? (
                                <input
                                    name="ime"
                                    value={azuriraniUser.ime}
                                    onChange={izmenaKorisnika}
                                />
                            ) : (
                                u.ime
                            )}
                        </td>
                        <td>
                            {azuriraniUser?.id === u.id ? (
                                <input
                                    name="prezime"
                                    value={azuriraniUser.prezime}
                                    onChange={izmenaKorisnika}
                                />
                            ) : (
                                u.prezime
                            )}
                        </td>
                        <td>
                            {azuriraniUser?.id === u.id ? (
                                <input
                                    name="email"
                                    value={azuriraniUser.email}
                                    onChange={izmenaKorisnika}
                                />
                            ) : (
                                u.email
                            )}
                        </td>
                        <td>
                            {azuriraniUser?.id === u.id ? (
                                <select
                                    name="tip"
                                    value={azuriraniUser.tip}
                                    onChange={izmenaKorisnika}
                                >
                                    <option value="ADMIN">ADMIN</option>
                                    <option value="EVENT_CREATOR">EVENT_CREATOR</option>
                                </select>
                            ) : (
                                u.tip
                            )}
                        </td>
                        <td>
                            {azuriraniUser?.id === u.id ? (
                                <>
                                    <Button variant="success" onClick={sacuvajIzmene}>
                                        Sačuvaj
                                    </Button>{" "}

                                </>
                            ) : (
                                <Button variant="primary" onClick={() => editing(u)}>
                                    Izmeni
                                </Button>
                            )}
                        </td>
                        <td>
                            {u.status === 1 ? (
                                <Button
                                    variant="danger"
                                    onClick={() => setUserStatus(u.id, false)}
                                >
                                    Deaktiviraj
                                </Button>
                            ) : (
                                <Button
                                    variant="success"
                                    onClick={() => setUserStatus(u.id, true)}
                                >
                                    Aktiviraj
                                </Button>
                            )}
                        </td>
                    </tr>
                ))}
                </tbody>
            </Table>

            <div className="d-flex justify-content-between my-3">
                <Button
                    disabled={page === 1}
                    onClick={() => setPage(prev => prev - 1)}>
                    Prethodna
                </Button>
                <span>Stranica {page}</span>
                <Button
                    disabled={users.length < 10}
                    onClick={() => setPage(prev => prev + 1)}>
                    Sledeća
                </Button>
            </div>
        </div>
    );
};
export default KorisniciEkran;