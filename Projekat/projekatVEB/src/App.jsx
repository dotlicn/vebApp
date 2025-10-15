import './App.css';
import {BrowserRouter as Router, Routes, Route, Navigate} from "react-router-dom";
import NavigationBar from "./components/NavigationBar";
import {lazy, Suspense, useEffect, useState} from "react";
import {isAdmin, isAuthenticated} from "./auth.js";
import {Spinner} from "react-bootstrap";





const LoginEkran = lazy(() => import("./ekrani/LoginEkran.jsx"));
const PublicEkran = lazy(() => import("./ekrani/PublicEkran.jsx"));
const EventCreatorEkran = lazy(() => import("./ekrani/EventCreatorEkran.jsx"));
const SearchEkran = lazy(() => import ("./ekrani/SearchEkran.jsx"));
const EventDetaljnoEkran = lazy(() => import("./components/EventDetaljnoEkran.jsx"));
const CategoryEkran = lazy(() => import("./ekrani/CategoryEkran.jsx"));
const ListaEventova = lazy(() => import("./components/ListaEventova.jsx"));
const KorisniciEkran = lazy(() => import("./ekrani/KorisniciEkran.jsx"));
const EventPoKategorijiEkran = lazy(() => import("./components/EventPoKategorijiEkran.jsx"));


// eslint-disable-next-line react/prop-types
const PrivateRoute = ({element, dostupneRute = []}) => {
    if (!isAuthenticated()) {
        return <Navigate to="/login" />;
    }
    const role = isAdmin();
    if (!dostupneRute.includes(role)) {
        return <Navigate to="/" />;
    }
    return element;


};
function App() {
   const [currentDate, setCurrentDate] = useState('');
    useEffect(() => {
        const date = new Date();                        //padStart dodaje nule ispred broj dok ne bude duzina 2
        const formattedDate = `${String(date.getDate()).padStart(2, '0')}.${String(date.getMonth() + 1).padStart(2, '0')}.${date.getFullYear()}`;
        setCurrentDate(formattedDate);


    }, []);

    return (
        <Router>
            <NavigationBar/>
            <main className="pt-5">
                <Suspense fallback={
                    <div className="d-flex justify-content-center my-5">
                        <Spinner animation="border" role="status">
                            <span className="visually-hidden">Loading...</span>
                        </Spinner>
                    </div>
                }>
                    <Routes>
                        <Route path="/" element={<PublicEkran />} />
                        <Route path="/login" element={<LoginEkran />} />
                        <Route path="/creator" element={<PrivateRoute element={<EventCreatorEkran />} dostupneRute={["EVENT_CREATOR"]} />}/>
                        <Route path="/categories" element={<CategoryEkran />} />
                        <Route path="/events" element={<ListaEventova />} />
                        <Route path="/events/:id" element={<EventDetaljnoEkran />} />
                        <Route path="events/categories/:id" element={<EventPoKategorijiEkran />} />
                        <Route path="/search" element={<SearchEkran />} />
                        <Route path="/users" element={<PrivateRoute element={<KorisniciEkran />} dostupneRute={["ADMIN"]} />}/>
                    </Routes>
                </Suspense>
            </main>

            <footer style={{ textAlign: 'center', marginTop: '2rem' }}>
                <h4>Računarski Fakultet</h4>
                <p>{currentDate}</p>
            </footer>
        </Router>
    );
}

export default App;