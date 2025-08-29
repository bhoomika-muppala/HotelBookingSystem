import java.sql.*;

public class BookingDAO {
    public void bookRoom(int customerId, int roomId, String checkIn, String checkOut) {
        String sql = "INSERT INTO bookings (customer_id, room_id, check_in, check_out) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, customerId);
            stmt.setInt(2, roomId);
            stmt.setDate(3, Date.valueOf(checkIn));
            stmt.setDate(4, Date.valueOf(checkOut));
            stmt.executeUpdate();

            // Update room availability
            new RoomDAO().updateRoomAvailability(roomId, false);
            System.out.println("Room booked successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewBookings() {
        String sql = "SELECT b.booking_id, c.name, r.room_number, b.check_in, b.check_out " +
                     "FROM bookings b " +
                     "JOIN customers c ON b.customer_id = c.customer_id " +
                     "JOIN rooms r ON b.room_id = r.room_id";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("Booking ID: " + rs.getInt("booking_id") +
                                   ", Customer: " + rs.getString("name") +
                                   ", Room: " + rs.getString("room_number") +
                                   ", Check-in: " + rs.getDate("check_in") +
                                   ", Check-out: " + rs.getDate("check_out"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
