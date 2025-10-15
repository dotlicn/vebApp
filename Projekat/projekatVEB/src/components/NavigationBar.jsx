import {Navbar, Nav, Container, Button, FormControl, Form} from "react-bootstrap";
import { Link, useLocation, useNavigate } from "react-router-dom";
import {isAuthenticated, logout,isAdmin} from "../auth.js";
import {useEffect, useState} from "react";

const NavigationBar = () =>{
    const location = useLocation();
    const navigate = useNavigate();
    const[search,setSearch] = useState("");
    const[username,setUsername] = useState("");

    const searchText = (e) =>{
        e.preventDefault();
        navigate(`/search?query=${encodeURIComponent(search)}`);


    }
    const auth = isAuthenticated();
    const role = isAdmin();
    useEffect(() => {
        if (auth) {
            const storedName = sessionStorage.getItem("userName");
            if (storedName) setUsername(storedName);
        } else {
            setUsername("");
        }
    }, [auth]);
    return(
        <Navbar bg = "primary" variant ="dark" expand ="lg" fixed="top">
            <Container>
                <Navbar.Brand as ={Link} to ="/">RAF Event Sajt</Navbar.Brand>
                <div className="ms-auto">
                    {username && <span className="fw-bold">Prijavljeni korisnik: {username}</span>}
                </div>
                <Navbar.Toggle aria-controls="basic-navbar-nav" />
                <Navbar.Collapse id="basic-navbar-nav">
                    <Nav className="ms-auto">
                        {!auth && (
                            <>
                                <Nav.Link as={Link} to="/" className={location.pathname === "/" ? "active" : ""}>
                                    Početna
                                </Nav.Link>
                                <Nav.Link as={Link} to="/najposeceniji" className={location.pathname === "/najposeceniji" ? "active" : ""}>
                                    Najposećeniji
                                </Nav.Link>
                                <Nav.Link as={Link} to="/categories" className={location.pathname.startsWith("/categories") ? "active" : ""}>
                                    Kategorije
                                </Nav.Link>
                                <Form className="d-flex me-2" onSubmit={searchText}>
                                    <FormControl
                                        type="search"
                                        placeholder="Pretraga po naslovu/tekstu..."
                                        value={search}
                                        onChange={(e) => setSearch(e.target.value)}
                                        className="me-2"
                                    />
                                    <Button type="submit" variant="light">Search</Button>
                                </Form>
                            </>
                        )}
                        {auth && role === "EVENT_CREATOR" && (
                            <>
                                <Nav.Link as={Link} to="/categories" className={location.pathname === "/categories" ? "active" : ""}>
                                    Kategorije
                                </Nav.Link>

                                <Nav.Link as={Link} to="/events" className={location.pathname === "/events" ? "active" : ""}>
                                    Događaji
                                </Nav.Link>
                                <Form className="d-flex me-2" onSubmit={searchText}>
                                    <FormControl
                                        type="search"
                                        placeholder="Pretraga dogadjaja..."
                                        value={search}
                                        onChange={(e) => setSearch(e.target.value)}
                                        className="me-2"
                                    />
                                    <Button type="submit" variant="light">Search</Button>
                                </Form>
                            </>
                        )}
                        {auth && role === "ADMIN" && (
                            <>
                                <Nav.Link as={Link} to="/categories" className={location.pathname === "/categories" ? "active" : ""}>
                                    Kategorije
                                </Nav.Link>
                                <Nav.Link as={Link} to="/events" className={location.pathname === "/events" ? "active" : ""}>
                                    Događaji
                                </Nav.Link>
                                <Nav.Link as={Link} to="/users" className={location.pathname === "/users" ? "active" : ""}>
                                    Korisnici
                                </Nav.Link>
                                <Form className="d-flex me-2" onSubmit={searchText}>
                                    <FormControl
                                        type="search"
                                        placeholder="Pretraga dogadjaja..."
                                        value={search}
                                        onChange={(e) => setSearch(e.target.value)}
                                        className="me-2"
                                    />
                                    <Button type="submit" variant="light">Search</Button>
                                </Form>
                            </>
                        )}
                    </Nav>


                    {auth ? (
                        <Button variant="danger" onClick={() =>{ logout(navigate)}}>Logout</Button>
                    ) : (
                        <Button variant="success" as={Link} to="/login">Login</Button>
                    )}
                </Navbar.Collapse>
            </Container>
        </Navbar>
    );
};
export default NavigationBar