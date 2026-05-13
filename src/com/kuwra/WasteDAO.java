package com.kuwra;

import java.sql.*;

/**
 * DAO Pattern: Separates the data access logic from the user interface.
 * Handles all interactions with the Oracle Cloud Database.
 */
public class WasteDAO {

    // A small helper class to hold the results of the analysis
    public static class WasteStats {
        public int totalBins;
        public double totalWeight;
        public double avgWeight;

        public WasteStats(int totalBins, double totalWeight, double avgWeight) {
            this.totalBins = totalBins;
            this.totalWeight = totalWeight;
            this.avgWeight = avgWeight;
        }
    }

    public WasteStats getWasteStats(String category) throws SQLException {
        Connection conn = DBConnection.getInstance();

        // Use CallableStatement to call the Stored Procedure
        String sql = "{call analyze_appointment_status(?, ?, ?, ?)}";
        // Note: If you renamed your procedure in Oracle to 'analyze_waste', change it here!

        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            cstmt.setString(1, category);
            cstmt.registerOutParameter(2, Types.NUMERIC);
            cstmt.registerOutParameter(3, Types.NUMERIC);
            cstmt.registerOutParameter(4, Types.NUMERIC);

            cstmt.execute();

            return new WasteStats(
                    cstmt.getInt(2),
                    cstmt.getDouble(3),
                    cstmt.getDouble(4)
            );
        }
    }
}