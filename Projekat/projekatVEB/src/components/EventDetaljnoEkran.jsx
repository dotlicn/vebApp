import _axios from "../axiosInstance.js";
import {useEffect, useState} from "react";
import {useParams} from "react-router-dom";
import {getUserId, isAuthenticated} from "../auth.js";

const EventDetaljnoEkran = () => {
    const { id } = useParams();
    const[event,setEvent] = useState(null);
    const[comments,setComments] = useState([]);
    const [newComment, setNewComment] = useState("");
    const[page, setPage] = useState(1);
    const fetchEvent = async () => {
        try {
            const response = await _axios.get(`api/events/${id}`);
            setEvent(response.data);
        }
        catch (e){
            console.log(e);
    }

    }
    const fetchComments = async () =>{
        try {
            const res = await _axios.get(`api/comments/event/${id}?page=${page}`)
            setComments(res.data);

        }
        catch (e) {
            console.log(e);

        }
    }
    const addComments = async () =>{
        try {
            const now = new Date();
            const dateArray = [
                now.getFullYear(),
                now.getMonth() + 1,
                now.getDate(),
                now.getHours(),
                now.getMinutes(),
                now.getSeconds()
            ];
            await _axios.post("api/comments", {
                imeAutora : getUserId() || "Anonimni autor",
                tekst: newComment,
                eventId: parseInt(id),
                date: dateArray

            });
            setNewComment("");
            fetchComments();


        }
        catch (e) {
            console.log(e);

        }
    }
    const addRsvp = async () => {
        try {
            const userId = isAuthenticated() ? getUserId() : null;
            const now = new Date();
            const datum_Prijave = now.getFullYear() + "-" +
                String(now.getMonth()+1).padStart(2,'0') + "-" +
                String(now.getDate()).padStart(2,'0') + "T" +
                String(now.getHours()).padStart(2,'0') + ":" +
                String(now.getMinutes()).padStart(2,'0') + ":" +
                String(now.getSeconds()).padStart(2,'0');
            const payload = {
                idAutora: userId,
                idEventa: parseInt(id),
                datumPrijave: datum_Prijave
            };
            await _axios.post(`api/rsvp/events/${id}`,payload)
        }
        catch (e) {
            console.log(e);

        }
    }
    const formatArrayDate = (date) => {
        if (!date) return "Nepoznato";
        if (Array.isArray(date)) {
            const d = new Date(date[0], (date[1] || 1) - 1, date[2], date[3] || 0, date[4] || 0, date[5] || 0);
            if (isNaN(d.getTime())) return "Nepoznato";
            return d.toLocaleString("sr-RS", {
                day: "2-digit",
                month: "2-digit",
                year: "numeric",
                hour: "2-digit",
                minute: "2-digit",
            });
        }
    };

    useEffect(() => {
        fetchEvent();
    }, [id]);

    useEffect(() => {
        fetchComments();
    }, [page, id]);
    if (!event) {
        return <p>Učitavanje događaja...</p>;
    }

    return (
        <div style={{ padding: "20px" }}>
            <h1>{event.naslov}</h1>
            <p>{event.opis}</p>
            <p>
                <strong>Datum i vreme održavanja:</strong>{" "}
                {event.datum_Odrzavanja ? new Date(event.datum_Odrzavanja).toLocaleString("sr-RS") : "Nepoznato"}
            </p>
            <p>
                <strong>Lokacija:</strong> {event.lokacija || "Nepoznata"}
            </p>
            <p>
                <strong>Datum kreiranja:</strong>{" "}
                {formatArrayDate(event.vreme_Kreiranja)}
            </p>
            <p>
                <strong>Autor:</strong> {event.autorIme || "Nepoznato"}
            </p>
            <p>
                <strong>Kategorija:</strong> {event.kategorijaIme|| "Nepoznata"}
            </p>
            <p>
                <strong>Tagovi:</strong>{" "}
                {event.tagovi && event.tagovi.length > 0 ? event.tagovi.join(", ") : "Nema tagova"}
            </p>

            {event.maxKapacitet !== 0 && (
                <div>
                    {event.maxKapacitet !== 0 && (
                        <div>
                            <button onClick={addRsvp}>Prijavi se</button>
                        </div>
                    )}

                </div>
            )}
            <div style={{ marginTop: "10px" }}>
                <h4>Komentari:</h4>
                <ul style={{ listStyle: "none", paddingLeft: 0 }}>
                    {comments.map(c => (
                        <li key={c.id}>
                            <strong>{c.imeAutora}:</strong> {c.tekst} <em>({formatArrayDate(c.date)})</em>
                        </li>
                    ))}
                </ul>

                <textarea
                    value={newComment}
                    onChange={(e) => setNewComment(e.target.value)}
                    placeholder="Unesite komentar"
                    style={{ width: "100%", marginTop: "5px" }}
                />
                <button onClick={addComments} style={{ marginTop: "5px" }}>
                    Dodaj komentar
                </button>
                <div style={{ display: "flex", justifyContent: "space-between", marginTop: "20px", maxWidth: "400px", marginLeft: "auto", marginRight: "auto" }}>
                    <button
                        disabled={page === 1}
                        onClick={() => setPage(prev => prev - 1)}>
                        Prethodni
                    </button>
                    <span>Stranica komentara {page}</span>
                    <button
                        disabled={comments.length === 0 || comments.length < 10}
                        onClick={() => setPage(prev => prev + 1)}
                    >
                        Sledeći
                    </button>
                </div>
            </div>
        </div>
    );
};

export default EventDetaljnoEkran;
