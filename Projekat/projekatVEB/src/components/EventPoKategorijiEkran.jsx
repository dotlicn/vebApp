import {Link, useParams} from "react-router-dom";
import {useEffect, useState} from "react";
import _axios from "../axiosInstance.js";
const EventPoKateforijiEkran = () => {


    const {id} = useParams();
    const [events, setEvent] = useState([]);
    const [page,setPage] = useState(1);


    const fetchEvents = async () => {
        try {
            const response = await _axios.get(`api/events/category/${id}?page=${page}`)
            setEvent(response.data);
        } catch (e) {
            console.log(e);

        }
    }
    useEffect(() => {
        fetchEvents();
    }, [id, page]);

    return (
        <div className="container my-4">
            <h2>Događaji u kategoriji</h2>
            {events.length === 0 ? (
                <p>Nema događaja u ovoj kategoriji.</p>
            ) : (
                <ul style={{ listStyle: "none", padding: 0 }}>
                    {events.map(event => (
                        <li key={event.id} className="list-group-item">
                            <Link to={`/events/${event.id}`}>
                                <strong>{event.naslov}</strong>
                            </Link>
                            <p>
                                {event.opis
                                    ? event.opis.length > 100
                                        ? event.opis.slice(0, 100) + "..."
                                        : event.opis
                                    : "Bez opisa"}
                            </p>
                        </li>
                    ))}
                </ul>
            )}
            <div className="mt-3">
                <button disabled={page === 1} onClick={() => setPage(prev => prev - 1)}>
                    Prethodna
                </button>
                <span className="mx-2">Stranica: {page}</span>
                <button onClick={() => setPage(prev => prev + 1)}>
                    Sledeća
                </button>
            </div>
        </div>
    );
}

export default EventPoKateforijiEkran;
