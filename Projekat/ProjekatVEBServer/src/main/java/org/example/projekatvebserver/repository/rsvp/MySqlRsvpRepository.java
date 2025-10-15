package org.example.projekatvebserver.repository.rsvp;

import org.example.projekatvebserver.entities.RSVP;
import org.example.projekatvebserver.repository.MySqlAbstractRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MySqlRsvpRepository extends MySqlAbstractRepository implements RsvpRepository {

    @Override
    public RSVP createRSVP(RSVP rsvp) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = this.newConnection();
            String[] generatedColumns = {"id"};
            preparedStatement = connection.prepareStatement(
                    "INSERT INTO rsvp(korisnik_id, event_id, datum_prijave) VALUES (?, ?, ?)",
                    generatedColumns
            );
            if (rsvp.getIdAutora() != null) {
                preparedStatement.setInt(1, rsvp.getIdAutora());
            } else {
                preparedStatement.setNull(1, java.sql.Types.INTEGER);
            }
            preparedStatement.setInt(2, rsvp.getIdEventa());
            preparedStatement.setTimestamp(3, Timestamp.valueOf(rsvp.getDatumPrijave()));
            preparedStatement.executeUpdate();

            resultSet = preparedStatement.getGeneratedKeys();
            if (resultSet.next()) {
                rsvp.setId(resultSet.getInt(1));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeStatement(preparedStatement);
            this.closeResultSet(resultSet);
            this.closeConnection(connection);
        }
        return rsvp;
    }
    @Override
    public List<RSVP> findByIdEventa(int idEventa) {
        List<RSVP> rsvps = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement(
                    "SELECT * FROM rsvp WHERE event_id = ?"
            );
            preparedStatement.setInt(1, idEventa);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                RSVP rsvp = new RSVP();
                rsvp.setId(resultSet.getInt("id"));
                rsvp.setIdAutora(resultSet.getInt("korisnik_id"));
                rsvp.setIdEventa(resultSet.getInt("event_id"));
                Timestamp ts = resultSet.getTimestamp("datum_prijave");
                if (ts != null) rsvp.setDatumPrijave(ts.toLocalDateTime());
                rsvps.add(rsvp);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeStatement(preparedStatement);
            this.closeResultSet(resultSet);
            this.closeConnection(connection);
        }
        return rsvps;
    }

    @Override
    public List<RSVP> findAllRsvp() {
        List<RSVP> rsvps = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement(
                    "SELECT id, korisnik_id, event_id, datum_prijave FROM rsvp"
            );
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                RSVP rsvp = new RSVP();
                rsvp.setId(resultSet.getInt("id"));
                rsvp.setIdAutora(resultSet.getInt("korisnik_id"));
                rsvp.setIdEventa(resultSet.getInt("event_id"));
                Timestamp ts = resultSet.getTimestamp("datum_prijave");
                if (ts != null) rsvp.setDatumPrijave(ts.toLocalDateTime());
                rsvps.add(rsvp);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeStatement(preparedStatement);
            this.closeResultSet(resultSet);
            this.closeConnection(connection);
        }
        return rsvps;
    }

    @Override
    public void deleteRSVP(int id) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement(
                    "DELETE FROM rsvp WHERE id = ?"
            );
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
    public List<RSVP> findRsvpByUserId(int idAutora) {
        List<RSVP> rsvps = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement(
                    "SELECT * FROM rsvp WHERE korisnik_id = ?"
            );
            preparedStatement.setInt(1, idAutora);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                RSVP rsvp = new RSVP();
                rsvp.setId(resultSet.getInt("id"));
                rsvp.setIdAutora(resultSet.getInt("korisnik_id"));
                rsvp.setIdEventa(resultSet.getInt("event_id"));
                Timestamp ts = resultSet.getTimestamp("datum_prijave");
                if (ts != null) rsvp.setDatumPrijave(ts.toLocalDateTime());
                rsvps.add(rsvp);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeStatement(preparedStatement);
            this.closeResultSet(resultSet);
            this.closeConnection(connection);
        }
        return rsvps;
    }

}
