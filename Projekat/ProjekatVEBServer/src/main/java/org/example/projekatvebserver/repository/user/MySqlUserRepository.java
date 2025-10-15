package org.example.projekatvebserver.repository.user;

import org.example.projekatvebserver.entities.User;
import org.example.projekatvebserver.repository.MySqlAbstractRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MySqlUserRepository extends MySqlAbstractRepository implements UserRepository {
    @Override
    public User addUser(User user) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            connection = this.newConnection();
            String[] dodavanjeKolona = {"id"};
            preparedStatement = connection.prepareStatement(
                    "INSERT INTO users1(email,ime,prezime,tip,status,lozinka) VALUES (?,?,?,?,?,?)",
                    dodavanjeKolona);

            preparedStatement.setString(1, user.getEmail());
            preparedStatement.setString(2, user.getIme());
            preparedStatement.setString(3, user.getPrezime());
            preparedStatement.setString(4, user.getTip().name());
            preparedStatement.setInt(5, user.getStatus());
            preparedStatement.setString(6, user.getLozinkaHash());
            preparedStatement.executeUpdate();

            resultSet = preparedStatement.getGeneratedKeys();
            if (resultSet.next()) {
                long newId = resultSet.getLong(1);
                user.setId(newId);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeResultSet(resultSet);
            this.closeStatement(preparedStatement);
            this.closeConnection(connection);
        }
        return user;
    }
    @Override
    public User findUserById(long id) {
        User user = null;
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM users1 WHERE id = ?");
            preparedStatement.setLong(1, id);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                user = new User();
                user.setId(resultSet.getLong("id"));
                user.setEmail(resultSet.getString("email"));
                user.setIme(resultSet.getString("ime"));
                user.setPrezime(resultSet.getString("prezime"));
                user.setTip(User.Tip.valueOf(resultSet.getString("tip")));
                user.setStatus(resultSet.getInt("status"));
                user.setLozinkaHash(resultSet.getString("lozinka"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeResultSet(resultSet);
            this.closeStatement(preparedStatement);
            this.closeConnection(connection);
        }
        return user;
    }

    @Override
    public User findUserByEmail(String email) {
        User user = null;
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM users1 WHERE email = ?");
            preparedStatement.setString(1, email);

            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                user = new User();
                user.setId(resultSet.getLong("id"));
                user.setEmail(resultSet.getString("email"));
                user.setIme(resultSet.getString("ime"));
                user.setPrezime(resultSet.getString("prezime"));
                user.setTip(User.Tip.valueOf(resultSet.getString("tip")));
                user.setStatus(resultSet.getInt("status"));
                user.setLozinkaHash(resultSet.getString("lozinka"));
            }

        } catch (SQLException e) {
            System.out.println("Neuspešna konekcija: " + e.getMessage());
            e.printStackTrace();
        } finally {
            this.closeResultSet(resultSet);
            this.closeStatement(preparedStatement);
            this.closeConnection(connection);
        }
        return user;
    }



    @Override
    public void deleteUser(Long id) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;

        try {
            connection = this.newConnection();

            preparedStatement = connection.prepareStatement("DELETE FROM users1 WHERE id = ?");
            preparedStatement.setLong(1, id);

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeStatement(preparedStatement);
            this.closeConnection(connection);
        }
    }

    @Override
    public List<User> findAllUsers() {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<User> users = new ArrayList<>();
        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement("SELECT * from users1");
            resultSet = preparedStatement.executeQuery();
            while(resultSet.next()) {
                User user = new User();
                user.setId(resultSet.getLong("id"));
                user.setEmail(resultSet.getString("email"));
                user.setIme(resultSet.getString("ime"));
                user.setPrezime(resultSet.getString("prezime"));
                user.setTip(User.Tip.valueOf(resultSet.getString("tip")));
                user.setStatus(resultSet.getInt("status"));
                user.setLozinkaHash(resultSet.getString("lozinka"));
                users.add(user);
            }

        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        finally {
            this.closeResultSet(resultSet);
            this.closeStatement(preparedStatement);
            this.closeConnection(connection);
        }
        return users;
    }

    @Override
    public User updateUser(User user) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement("UPDATE users1 SET email = ?, ime = ?,prezime=?, tip=?, status=?, lozinka=? WHERE id = ?");
            preparedStatement.setString(1, user.getEmail());
            preparedStatement.setString(2, user.getIme());
            preparedStatement.setString(3, user.getPrezime());
            preparedStatement.setString(4, user.getTip().toString());
            preparedStatement.setInt(5, user.getStatus());
            preparedStatement.setString(6, user.getLozinkaHash());
            preparedStatement.setLong(7, user.getId());
            preparedStatement.executeUpdate();


        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeStatement(preparedStatement);
            this.closeResultSet(resultSet);
            this.closeConnection(connection);
        }
        return user;
    }

    @Override
    public List<User> find10Users(int page) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<User> users = new ArrayList<>();
        int limit = 10;
        int offset = (page - 1) * limit;

        try {
            connection = this.newConnection();
            preparedStatement = connection.prepareStatement("SELECT * from users1 LIMIT ? OFFSET ?");
            preparedStatement.setInt(1,limit);
            preparedStatement.setInt(2, offset);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()){
                User user = new User();
                user.setId(resultSet.getLong("id"));
                user.setEmail(resultSet.getString("email"));
                user.setIme(resultSet.getString("ime"));
                user.setPrezime(resultSet.getString("prezime"));
                user.setTip(User.Tip.valueOf(resultSet.getString("tip")));
                user.setStatus(resultSet.getInt("status"));
                user.setLozinkaHash(resultSet.getString("lozinka"));
                users.add(user);

            }

        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        finally {
            this.closeResultSet(resultSet);
            this.closeStatement(preparedStatement);
            this.closeConnection(connection);
        }
        return users;
    }
}