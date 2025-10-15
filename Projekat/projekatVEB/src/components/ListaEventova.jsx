import { useEffect, useState} from "react";
import _axios from "../axiosInstance.js";
import {isAdmin, getUserId} from "../auth.js";
import {Link} from "react-router-dom";



const ListaEventova = () => {
    const [events, setEvents] = useState([]);
    const [showForm, setShowForm] = useState(false);
    const userRole = isAdmin();
    const [naslov,setNaslov] = useState("");
    const [opis, setOpis] = useState("")
    const [datumVreme, setDatumVreme] = useState("");
    const [lokacija, setLokacija] = useState("");
    const [kategorija, setKategorija] = useState("");
    const [maxKapacitet, setMaxKapacitet] = useState("");
    const [kategorije, setKategorije] = useState([]);
    const [editingEvent, setEditingEvent] = useState(null);
    const [page, setPage] = useState(1);
    const parseArrayDate = (arr) => {
        if (!arr || !Array.isArray(arr)) return null;
        return new Date(arr[0], arr[1] - 1, arr[2], arr[3] || 0, arr[4] || 0, arr[5] || 0);
    };
    const formatDateTime = (arr) => {
        const date = parseArrayDate(arr);
        if (!date || isNaN(date.getTime())) return "Nepoznato";
        return date.toLocaleString("sr-RS", {
            day: "2-digit",
            month: "2-digit",
            year: "numeric",
            hour: "2-digit",
            minute: "2-digit",
        });
    };
    const fetchEvents = async () => {
        try {
            const res = await _axios.get(`api/events?page=${page}`);
            setEvents(res.data);
        } catch (err) {
            console.error("Greska pri ucitavanju dogadjaja:", err);
        }
    };
    const startEdit = (event) => {
        setEditingEvent({
            ...event,
            datumVreme: event.datum_Odrzavanja
                ? new Date(event.datum_Odrzavanja).toISOString().slice(0,16)
                : "",
            autor: event.autor
        });
    };
    const saveEdit =async (e) =>{
        e.preventDefault();
        try {
            await _axios.put(`api/events/${editingEvent.id}`, {
                naslov: editingEvent.naslov,
                opis: editingEvent.opis,
                datumString: new Date(editingEvent.datumVreme).toISOString(),
                lokacija: editingEvent.lokacija,
                kategorija_id: parseInt(editingEvent.kategorija_id),
                max_kapacitet: editingEvent.max_kapacitet ? parseInt(editingEvent.max_kapacitet) : null,
                autor: editingEvent.autor
            });
            setEditingEvent(null);
            fetchEvents();
        } catch (e) {
          console.log(e);
        }
    };
    const fetchKategorije = async () => {
        try {
            const res = await _axios.get("api/categories");
            setKategorije(res.data);
        } catch (e) {
            console.log(e);
        }
    }
    const addEvent = async(e) =>{
        e.preventDefault();

        try {
            const autorId = getUserId();

            await _axios.post(`api/events`, {
                naslov,
                opis,
                datumString: new Date(datumVreme).toISOString(),
                lokacija,
                kategorija_id: parseInt(kategorija),
                autor: autorId,
                max_kapacitet: maxKapacitet ? parseInt(maxKapacitet) : null
        });
        setNaslov("");
        setOpis("");
        setDatumVreme("");
        setLokacija("");
        setKategorija("");
        setMaxKapacitet("");
        setShowForm(false);
        fetchEvents();
    } catch (e) {
        console.log(e);
    }
};
    const deleteEvent = async (id) =>{
        try {
            _axios.delete(`api/events/${id}`);
            fetchEvents();
        }
        catch (e) {
            console.log(e);

        }
    }
    useEffect(() => {
        fetchEvents();
        fetchKategorije();
    }, [page]);




    return (
        <div style={{ padding: "20px" }}>
            <h2>Najnoviji dogadjaji</h2>
            {(userRole === "ADMIN" || userRole === "EVENT_CREATOR") && (
                <>
                    <button onClick={() => setShowForm(!showForm)}>
                        {showForm ? "Zatvori formu" : "Dodaj dogadjaj"}
                    </button>
                    {editingEvent && (
                    <form onSubmit={saveEdit} style={{ marginTop: "20px", border: "1px solid #ccc", padding: "10px" }}>
                        <h3>Izmeni dogadjaj</h3>
                        <div>
                            <label>Naslov:</label>
                            <input
                                type="text"
                                value={editingEvent.naslov}
                                onChange={(e) => setEditingEvent({...editingEvent, naslov: e.target.value})}
                                required
                            />
                        </div>
                        <div>
                            <label>Opis:</label>
                            <input
                                type="text"
                                value={editingEvent.opis}
                                onChange={(e) => setEditingEvent({...editingEvent, opis: e.target.value})}
                                required
                            />
                        </div>
                        <div>
                            <label>Datum i vreme Eventa</label>
                        <input
                            type="datetime-local"
                            value={editingEvent.datumVreme}
                            onChange={(e) => setEditingEvent({...editingEvent, datumVreme: e.target.value})}
                            required
                        />
                        </div>
                        <div>
                            <label>Lokacija eventa</label>
                            <input
                                type="text"
                                value={editingEvent.lokacija}
                                onChange={(e) => setEditingEvent({...editingEvent, lokacija: e.target.value})}
                                required
                            />
                        </div>
                        <div>
                            <label>Kategorija eventa</label>
                            <select
                                value={editingEvent.kategorija_id}
                                onChange={(e) => setEditingEvent({...editingEvent, kategorija_id: e.target.value})}
                                required
                            >
                                <option value="">Izaberite kategoriju</option>
                                {kategorije.map((kat) => (
                                    <option key={kat.id} value={kat.id}>
                                        {kat.naziv}
                                    </option>
                                ))}
                            </select>
                        </div>
                        <div>
                            <label>Max kapacitet</label>
                            <input
                                type="number"
                                value={editingEvent.max_kapacitet}
                                onChange={(e) => setEditingEvent({...editingEvent, max_kapacitet: e.target.value})}
                                required
                            />
                        </div>
                        <button type="submit">Sacuvati izmene</button>
                        <button type="button" onClick={() => setEditingEvent(null)}>Otkazi izmenu</button>

                    </form>
                    )}
                    {showForm && (
                        <form onSubmit={addEvent} style={{ marginTop: "20px" }}>
                            <div>
                                <label>Naslov:</label>
                                <input
                                    type="text"
                                    value={naslov}
                                    onChange={(e) => setNaslov(e.target.value)}
                                    required
                                />
                            </div>
                            <div>
                                <label>Opis:</label>
                                <textarea
                                    value={opis}
                                    onChange={(e) => setOpis(e.target.value)}
                                    required
                                />
                            </div>
                            <div>
                                <label>Datum i vreme održavanja:</label>
                                <input
                                    type="datetime-local"
                                    value={datumVreme}
                                    onChange={(e) => setDatumVreme(e.target.value)}
                                    required
                                />
                            </div>
                            <div>
                                <label>Lokacija:</label>
                                <input
                                    type="text"
                                    value={lokacija}
                                    onChange={(e) => setLokacija(e.target.value)}
                                    required
                                />
                            </div>
                            <div>
                                <label>Kategorija:</label>
                                <select
                                    value={kategorija}
                                    onChange={(e) => setKategorija(e.target.value)}
                                    required
                                >
                                    <option value="">Izaberite kategoriju</option>
                                    {kategorije.map((kat) => (
                                        <option key={kat.id} value={kat.id}>
                                            {kat.naziv}
                                        </option>
                                    ))}
                                </select>
                            </div>
                            <div>
                                <label>Maksimalan kapacitet:</label>
                                <input
                                    type="number"
                                    value={maxKapacitet}
                                    onChange={(e) => setMaxKapacitet(e.target.value)}
                                />
                            </div>
                            <button type="submit">Sacuvaj dogadjaj</button>
                        </form>
                    )}
                </>
            )}


            {(userRole === "ADMIN" || userRole === "EVENT_CREATOR") && (
                <table border="1"
                       cellPadding="5"
                       style={{ margin: "20px auto", textAlign: "center" }}>
                    <thead>
                    <tr>
                        <th>Naslov</th>
                        <th>Opis</th>
                        <th>Datum kreiranja</th>
                        <th>Akcije</th>
                    </tr>
                    </thead>
                    <tbody>
                    {events.map(event => (
                        <tr key={event.id}>
                            <td>
                                <Link to={`/events/${event.id}`}>
                                    {event.naslov || "Nepoznato"}
                                </Link>
                            </td>
                            <td>{event.opis && event.opis.length > 100
                                ? event.opis.slice(0, 100) + "..."
                                : event.opis}</td>
                            <td>{formatDateTime(event.vreme_Kreiranja)}</td>
                            <td>
                                <button onClick={() => startEdit(event)}>Izmeni</button>
                                <button onClick={() => deleteEvent(event.id)}>Obriši</button>
                            </td>
                        </tr>
                    ))}
                    </tbody>
                </table>
            )}
            {!userRole && (
            <ul style={{ listStyle: "none", padding: 0 }}>
                {events.map(event => (
                    <li
                        key={event.id}
                        style={{
                            marginBottom: "20px",
                            borderBottom: "1px solid #ccc",
                            paddingBottom: "10px",
                        }}
                    >
                        <h3>
                            <Link to={`/events/${event.id}`}>
                                {event.naslov}
                            </Link>
                        </h3>
                        <p>
                            {event.opis && event.opis.length > 100
                                ? event.opis.slice(0, 100) + "..."
                                : event.opis}
                        </p>
                        <p>
                            <strong>Datum kreiranja:</strong>{" "}
                            {formatDateTime(event.vreme_Kreiranja)}
                        </p>

                        <p>
                            <strong>Lokacija:</strong> {event.lokacija}
                        </p>

                    </li>
                ))}
            </ul>
            )}
            <div style={{ display: "flex", justifyContent: "space-between", marginTop: "20px", maxWidth: "400px", marginLeft: "auto", marginRight: "auto" }}>
                <button disabled={page === 1} onClick={() => setPage(prev => prev - 1)}>Prethodna</button>
                <span>Stranica {page}</span>
                <button disabled={events.length < 10} onClick={() => setPage(prev => prev + 1)}>Sledeca</button>
            </div>
        </div>
    );
};


export default ListaEventova;


