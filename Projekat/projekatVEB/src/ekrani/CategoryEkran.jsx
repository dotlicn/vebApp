import {useEffect, useState} from "react";
import {Button, Form, Table} from "react-bootstrap";
import _axios from "../axiosInstance.js";
import {isAdmin} from "../auth.js";
import {Link} from "react-router-dom";


const CategoryPage = () => {
    const [categories, setCategories] = useState([]);
    const [newNaziv, setNewNaziv] = useState("");
    const [newOpis, setNewOpis] = useState("");
    const [editingId, setEditingId] = useState(null);
    const [editingName, setEditingName] = useState("");
    const [editingDesc, setEditingDesc] = useState("");
    const userRole = isAdmin();
    const [page,setPage] = useState(1);
    const fetchCategories = async () => {
        const res = await _axios.get(`api/categories?page=${page}`);
        setCategories(res.data);
    }
    useEffect(() => {
        fetchCategories();
    }, [page]);

    const addCategory = async (e) => {
        e.preventDefault();
        try {
            await _axios.post(`api/categories`, {naziv: newNaziv, opis: newOpis});
            setNewOpis("");
            setNewNaziv("");
            fetchCategories();
        } catch (e) {
            console.log(e);

        }
    }

    const saveEdit = async (id) => {
        try {
            await _axios.put(`api/categories/${id}`, {naziv: editingName, opis: editingDesc});
            setEditingId(null);
            setEditingName("");
            setEditingDesc("");
            fetchCategories();
        } catch (e) {
            console.log(e);

        }
    }
    const deleteCategory = async (id) => {
        try {
            await _axios.delete(`api/categories/${id}`);
            fetchCategories();
        } catch (e) {
            console.log(e);

        }
    }
    return (
        <div className="container my-4">
            <h2>Kategorije</h2>
            {(userRole === "ADMIN" ||userRole === "EVENT_CREATOR") && (
                <Form onSubmit={addCategory} className="mb-3 d-flex gap-2">
                    <input type="text" placeholder="Naziv" value={newNaziv} onChange={e => setNewNaziv(e.target.value)}
                           required/>
                    <input type="text" placeholder="Opis" value={newOpis} onChange={e => setNewOpis(e.target.value)}
                           required/>
                    <Button type="submit">Dodaj</Button>
                </Form>
            )}
            {(userRole === "ADMIN" || userRole === "EVENT_CREATOR") && (
                <Table border="1"
                       cellPadding="5"
                       style={{ margin: "20px auto", textAlign: "center" }}>
                    <thead>
                    <tr>
                        <th>Naziv</th>
                        <th>Opis</th>
                        <th>Akcije</th>
                    </tr>
                    </thead>
                    <tbody>
                    {categories.map(category => (
                        <tr key={category.id}>
                            <td>{editingId === category.id ?
                                <input value={editingName} onChange={e => setEditingName(e.target.value)} /> :
                                category.naziv
                            }
                            </td>
                            <td>{editingId === category.id ?
                                <input value={editingDesc} onChange={e => setEditingDesc(e.target.value)} /> :
                                category.opis
                            }
                            </td>
                            <td>
                                {editingId === category.id ?
                                    <Button onClick={() => saveEdit(category.id)}>Sačuvaj</Button> :
                                    <Button onClick={() => {
                                        setEditingId(category.id);
                                        setEditingName(category.naziv);
                                        setEditingDesc(category.opis);
                                    }}>Izmeni</Button>
                                }
                                <Button variant="danger" className="ms-2" onClick={() => deleteCategory(category.id)}>Obriši</Button>
                            </td>
                        </tr>
                    ))}
                    </tbody>
                </Table>
            )}

            {!userRole && (
                <div className="mt-3">
                    <h4>Lista kategorija</h4>
                    <ul style={{ listStyle: "none", padding: 0 }}>
                        {categories.map(category => (
                            <li key={category.id} className="list-group-item">
                                <Link to={`/events/categories/${category.id}`}>
                                    {category.naziv} - {category.opis}
                                </Link>
                            </li>
                        ))}
                    </ul>
                </div>
            )}
            <div style={{ display: "flex", justifyContent: "space-between", marginTop: "20px", maxWidth: "400px", marginLeft: "auto", marginRight: "auto" }}>
                <button disabled={page === 1} onClick={() => setPage(prev => prev - 1)}>Prethodna</button>
                <span>Stranica {page}</span>
                <button disabled={categories.length < 10} onClick={() => setPage(prev => prev + 1)}>Sledeća</button>
            </div>
        </div>


    );
}
export default CategoryPage;