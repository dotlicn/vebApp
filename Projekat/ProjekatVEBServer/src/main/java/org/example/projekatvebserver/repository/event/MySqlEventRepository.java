package org.example.projekatvebserver.repository.event;


import org.example.projekatvebserver.entities.Event;
import org.example.projekatvebserver.repository.MySqlAbstractRepository;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MySqlEventRepository extends MySqlAbstractRepository implements EventRepository {


    @Override
    public Event createEvent(Event event) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = this.newConnection();
            event.setVreme_Kreiranja(LocalDateTime.now());
            String[] generatedColumns = {"id"};
            preparedStatement = connection.prepareStatement("INSERT INTO events(naslov,opis,vreme_Kreiranja,datum_Odrzavanja,lokacija,broj_Poseta,autor,kategorija_id,max_kapacitet) values (?,?,?,?,?,?,?,?,?)", generatedColumns);
            preparedStatement.setString(1, event.getNaslov());
            preparedStatement.setString(2, event.getOpis());
            preparedStatement.setTimestamp(3, Timestamp.valueOf(event.getVreme_Kreiranja()));
            preparedStatement.setTimestamp(4, Timestamp.valueOf(event.getDatum_Odrzavanja()));
            preparedStatement.setString(5, event.getLokacija());
            preparedStatement.setInt(6, event.getBroj_Poseta());
            preparedStatement.setInt(7, event.getAutor());
            preparedStatement.setInt(8, event.getKategorija_id());
            preparedStatement.setInt(9, event.getMax_kapacitet());
            preparedStatement.executeUpdate();
            resultSet = preparedStatement.getGeneratedKeys();

            if (resultSet.next()) {
                event.setId(resultSet.getInt(1));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeStatement(preparedStatement);
            this.closeResultSet(resultSet);
            this.closeConnection(connection);
        }
        return event;
    }

    @Override
    public Event updateEvent(Event event) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement("UPDATE events SET naslov = ?, opis = ?,datum_Odrzavanja=?, lokacija=?, broj_Poseta=?, autor=?,kategorija_id=?,max_kapacitet=? WHERE id = ?");
            preparedStatement.setString(1, event.getNaslov());
            preparedStatement.setString(2, event.getOpis());
            preparedStatement.setTimestamp(3, Timestamp.valueOf(event.getDatum_Odrzavanja()));
            preparedStatement.setString(4, event.getLokacija());
            preparedStatement.setInt(5, event.getBroj_Poseta());
            preparedStatement.setInt(6, event.getAutor());
            preparedStatement.setInt(7, event.getKategorija_id());
            preparedStatement.setInt(8, event.getMax_kapacitet());
            preparedStatement.setInt(9, event.getId());


            preparedStatement.executeUpdate();


        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeStatement(preparedStatement);
            this.closeResultSet(resultSet);
            this.closeConnection(connection);
        }
        return event;
    }

    @Override
    public void deleteEvent(Integer id) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement("DELETE FROM events WHERE id = ?");
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeStatement(preparedStatement);
            this.closeConnection(connection);
        }
    }

    @Override
    public Event findEventById(Integer id) {
        Event event = null;
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement(
                    "SELECT id, naslov,opis,vreme_Kreiranja,datum_Odrzavanja,lokacija,broj_Poseta,autor,kategorija_id,max_kapacitet FROM events WHERE id = ?"
            );
            preparedStatement.setInt(1, id);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                event = new Event();
                event.setId(resultSet.getInt("id"));
                event.setNaslov(resultSet.getString("naslov"));
                event.setOpis(resultSet.getString("opis"));
                event.setVreme_Kreiranja(resultSet.getTimestamp("vreme_Kreiranja").toLocalDateTime());
                event.setDatum_Odrzavanja(resultSet.getTimestamp("datum_Odrzavanja").toLocalDateTime());
                event.setLokacija(resultSet.getString("lokacija"));
                event.setBroj_Poseta(resultSet.getInt("broj_poseta"));
                event.setAutor(resultSet.getInt("autor"));
                event.setKategorija_id(resultSet.getInt("kategorija_id"));
                int max = resultSet.getInt("max_kapacitet");
                if (!resultSet.wasNull()) {
                    event.setMax_kapacitet(max);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeStatement(preparedStatement);
            this.closeResultSet(resultSet);
            this.closeConnection(connection);
        }
        return event;
    }

    @Override
    public List<Event> findAllEvents() {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<Event> events = new ArrayList<>();
        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement(
                    "SELECT id, naslov,opis,vreme_Kreiranja,datum_Odrzavanja,lokacija,broj_Poseta,autor,kategorija_id,max_kapacitet FROM events"
            );
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Event event = new Event();
                event.setId(resultSet.getInt("id"));
                event.setNaslov(resultSet.getString("naslov"));
                event.setOpis(resultSet.getString("opis"));
                event.setVreme_Kreiranja(resultSet.getTimestamp("vreme_Kreiranja").toLocalDateTime());
                event.setDatum_Odrzavanja(resultSet.getTimestamp("datum_Odrzavanja").toLocalDateTime());
                event.setLokacija(resultSet.getString("lokacija"));
                event.setBroj_Poseta(resultSet.getInt("broj_poseta"));
                event.setAutor(resultSet.getInt("autor"));
                event.setKategorija_id(resultSet.getInt("kategorija_id"));
                int max = resultSet.getInt("max_kapacitet");
                if (!resultSet.wasNull()) {
                    event.setMax_kapacitet(max);
                }
                events.add(event);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeStatement(preparedStatement);
            this.closeResultSet(resultSet);
            this.closeConnection(connection);
        }
        return events;
    }

    @Override
    public List<Event> searchEvents(String tekst, int page) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        int limit = 10;
        int offset = (page - 1) * limit;
        List<Event> events = new ArrayList<>();
        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM events where naslov LIKE ? OR opis LIKE ? ORDER BY vreme_Kreiranja DESC LIMIT ? OFFSET ?");
            preparedStatement.setString(1,  tekst + "%");
            preparedStatement.setString(2, tekst + "%");
            preparedStatement.setInt(3, limit);
            preparedStatement.setInt(4, offset);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Event event = new Event();
                event.setId(resultSet.getInt("id"));
                event.setNaslov(resultSet.getString("naslov"));
                event.setOpis(resultSet.getString("opis"));
                event.setVreme_Kreiranja(resultSet.getTimestamp("vreme_Kreiranja").toLocalDateTime());
                event.setDatum_Odrzavanja(resultSet.getTimestamp("datum_Odrzavanja").toLocalDateTime());
                event.setLokacija(resultSet.getString("lokacija"));
                event.setBroj_Poseta(resultSet.getInt("broj_poseta"));
                event.setAutor(resultSet.getInt("autor"));
                event.setKategorija_id(resultSet.getInt("kategorija_id"));
                int max = resultSet.getInt("max_kapacitet");
                if (!resultSet.wasNull()) {
                    event.setMax_kapacitet(max);
                }
                events.add(event);

            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        finally {
            this.closeStatement(preparedStatement);
            this.closeResultSet(resultSet);
            this.closeConnection(connection);

        }
        return events;
    }

    @Override
    public List<Event> pronadjiPoIdKategorija(Integer kategorija_id, int page) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<Event> events = new ArrayList<>();
        int limit = 10;
        int offset = (page - 1) * limit;
        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement("SELECT id,naslov,opis,vreme_Kreiranja FROM events where kategorija_id = ? ORDER BY vreme_Kreiranja DESC LIMIT ? OFFSET ?");
            preparedStatement.setInt(1, kategorija_id);
            preparedStatement.setInt(2, limit);
            preparedStatement.setInt(3, offset);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Event event = new Event();
                event.setId(resultSet.getInt("id"));
                event.setNaslov(resultSet.getString("naslov"));
                event.setOpis(resultSet.getString("opis"));
                event.setVreme_Kreiranja(resultSet.getTimestamp("vreme_Kreiranja").toLocalDateTime());
                events.add(event);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeStatement(preparedStatement);
            this.closeResultSet(resultSet);
            this.closeConnection(connection);
        }
        return events;
    }

    @Override
    public List<Event> find10Events(int page) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<Event> events = new ArrayList<>();
        int limit = 10;
        int offset = (page - 1) * limit;
        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement("SELECT * from events ORDER BY vreme_Kreiranja DESC LIMIT ? OFFSET ? ");
            preparedStatement.setInt(1,limit);
            preparedStatement.setInt(2,offset);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                Event event = new Event();
                event.setId(resultSet.getInt("id"));
                event.setNaslov(resultSet.getString("naslov"));
                event.setOpis(resultSet.getString("opis"));
                event.setVreme_Kreiranja(resultSet.getTimestamp("vreme_Kreiranja").toLocalDateTime());
                event.setDatum_Odrzavanja(resultSet.getTimestamp("datum_Odrzavanja").toLocalDateTime());
                event.setLokacija(resultSet.getString("lokacija"));
                event.setBroj_Poseta(resultSet.getInt("broj_poseta"));
                event.setAutor(resultSet.getInt("autor"));
                event.setKategorija_id(resultSet.getInt("kategorija_id"));
                int max = resultSet.getInt("max_kapacitet");
                if (!resultSet.wasNull()) {
                    event.setMax_kapacitet(max);
                }
                events.add(event);
            }
            }
        catch (SQLException e) {
            e.printStackTrace();
        }
        finally {
            this.closeStatement(preparedStatement);
            this.closeResultSet(resultSet);
            this.closeConnection(connection);
        }
        return events;
    }

}
