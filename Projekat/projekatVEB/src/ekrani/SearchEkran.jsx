import {Link, useLocation} from "react-router-dom";
import {useEffect, useState} from "react";
import _axios from "../axiosInstance.js";
import {isAdmin} from "../auth.js";



const SearchEkran = () => {

    function useQuery() {
        return new URLSearchParams(useLocation().search);
    }
    const query = useQuery();
    const[rezultat,setRezultat]= useState([]);
    const searchText = query.get('query') || '';
    const[page,setPage] = useState(1);
    const userRole = isAdmin();

    useEffect(() => {
        setPage(1);
    }, [searchText]);


    useEffect(() => {
        if (!searchText) return;

        _axios.get(`/api/events/search`, {
            params: { tekst: searchText, page }
        })
            .then(res => setRezultat(res.data))
            .catch(err => console.error(err));
    }, [searchText, page]);
    return (
        <div>
           <h3>Rezultati pretrage:</h3>
                {(userRole === "ADMIN" || userRole === "EVENT_CREATOR") ? (
                    <table border="1" cellPadding="5" style={{ margin: "20px auto", textAlign: "center" }}>
                        <thead>
                        <tr>
                            <th>Naslov</th>
                            <th>Opis</th>
                        </tr>
                        </thead>
                        <tbody>
                        {rezultat.map(event => (
                            <tr key={event.id}>
                                <td>
                                    <Link to={`/events/${event.id}`}>
                                        {event.naslov}
                                    </Link>
                                </td>
                                <td>
                                    {event.opis && event.opis.length > 100
                                        ? event.opis.slice(0, 100) + "..."
                                        : event.opis}
                                </td>
                            </tr>
                        ))}
                        </tbody>
                    </table>
                ) : (
                    <ul style={{ listStyle: "none", paddingLeft: 0 }}>
                        {rezultat.map(event => (
                            <li key={event.id}>
                                <h5>
                                    <p>Naslov:</p>
                                    <Link to={`/events/${event.id}`}>
                                        {event.naslov}
                                    </Link>
                                </h5>
                                <p> Opis eventa: {event.opis && event.opis.length > 100
                                    ? event.opis.slice(0, 100) + "..."
                                    : event.opis}</p>
                            </li>
                        ))}
                    </ul>
                )}
                <div
                    style={{
                        display: "flex",
                        justifyContent: "space-between",
                        marginTop: "20px",
                        maxWidth: "400px",
                        marginLeft: "auto",
                        marginRight: "auto",
                    }}
                >
                    <button
                        disabled={page === 1}
                        onClick={() => setPage((prev) => prev - 1)}
                    >
                        Prethodna
                    </button>
                    <span>Stranica {page}</span>
                    <button
                        disabled={rezultat.length < 10}
                        onClick={() => setPage((prev) => prev + 1)}
                    >
                        Sledeća
                    </button>
                </div>
        </div>
);
};

                export default SearchEkran;
