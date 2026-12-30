package dao;

import database.DBConnection;
import model.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {

    public boolean addMember(Member member) {

        String sql = "INSERT INTO members (member_id, full_name, email, phone_number, address, registration_date, active) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, member.getMemberId());
            statement.setString(2, member.getFullName());
            statement.setString(3, member.getEmail());
            statement.setString(4, member.getPhoneNumber());
            statement.setString(5, member.getAddress());
            statement.setDate(6, Date.valueOf(member.getRegistrationDate()));
            statement.setBoolean(7, member.isActive());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public List<Member> getAllMembers() {

        List<Member> members = new ArrayList<>();

        String sql = "SELECT * FROM members";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                Member member = new Member(
                        result.getString("member_id"),
                        result.getString("full_name"),
                        result.getString("email"),
                        result.getString("phone_number"),
                        result.getString("address"),
                        result.getDate("registration_date").toLocalDate(),
                        result.getBoolean("active")
                );

                members.add(member);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return members;
    }

    public boolean updateMember(Member member) {

        String sql = "UPDATE members SET full_name = ?, email = ?, phone_number = ?, address = ?, active = ? WHERE member_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, member.getFullName());
            statement.setString(2, member.getEmail());
            statement.setString(3, member.getPhoneNumber());
            statement.setString(4, member.getAddress());
            statement.setBoolean(5, member.isActive());
            statement.setString(6, member.getMemberId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public boolean deleteMember(String memberId) {

        String sql = "DELETE FROM members WHERE member_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, memberId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public Member getMemberById(String memberId) {

        String sql = "SELECT * FROM members WHERE member_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, memberId);

            ResultSet result = statement.executeQuery();

            if (result.next()) {

                return new Member(
                        result.getString("member_id"),
                        result.getString("full_name"),
                        result.getString("email"),
                        result.getString("phone_number"),
                        result.getString("address"),
                        result.getDate("registration_date").toLocalDate(),
                        result.getBoolean("active")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }
}