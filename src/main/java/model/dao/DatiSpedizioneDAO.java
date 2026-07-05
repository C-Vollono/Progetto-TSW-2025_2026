package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.bean.DatiSpedizioneBean;
import util.ConPool;

//DAO per operazioni CRUD sui dati di spedizione
public class DatiSpedizioneDAO {

	// Salvataggio di un nuovo indirizzo
    public void doSave(DatiSpedizioneBean spedizione) throws SQLException {
        String sql = "INSERT INTO Dati_spedizione (ID_Utente, Telefono, Numero_civico, Via, Cap, Citta, Provincia) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, spedizione.getIdUtente());
            ps.setString(2, spedizione.getTelefono());
            ps.setString(3, spedizione.getNumeroCivico());
            ps.setString(4, spedizione.getVia());
            ps.setString(5, spedizione.getCap());
            ps.setString(6, spedizione.getCitta());
            ps.setString(7, spedizione.getProvincia());

            ps.executeUpdate();
        }
    }

    // Recupero di un indirizzo tramite chiave primaria)
    public DatiSpedizioneBean doRetrieveByKey(int idSpedizione) throws SQLException {
        String sql = "SELECT * FROM Dati_spedizione WHERE ID_spedizione = ?";

        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, idSpedizione);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToBean(rs);
                }
            }
        }
        return null;
    }

    // Recupero di tutti gli indirizzi associati a un utente
    public List<DatiSpedizioneBean> doRetrieveByUtente(int idUtente) throws SQLException {
        List<DatiSpedizioneBean> lista = new ArrayList<>();
        String sql = "SELECT * FROM Dati_spedizione WHERE ID_Utente = ?";

        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, idUtente);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapResultSetToBean(rs));
                }
            }
        }
        return lista;
    }

    // Aggiornamento di un indirizzo esistente
    public void doUpdate(DatiSpedizioneBean spedizione) throws SQLException {
        String sql = "UPDATE Dati_spedizione SET ID_Utente = ?, Telefono = ?, Numero_civico = ?, Via = ?, Cap = ?, Citta = ?, Provincia = ? WHERE ID_spedizione = ?";

        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, spedizione.getIdUtente());
            ps.setString(2, spedizione.getTelefono());
            ps.setString(3, spedizione.getNumeroCivico());
            ps.setString(4, spedizione.getVia());
            ps.setString(5, spedizione.getCap());
            ps.setString(6, spedizione.getCitta());
            ps.setString(7, spedizione.getProvincia());
            ps.setInt(8, spedizione.getIdSpedizione()); // Condizione WHERE

            ps.executeUpdate();
        }
    }

    // Eliminazione di un indirizzo
    public void doDelete(int idSpedizione) throws SQLException {
        String sql = "DELETE FROM Dati_spedizione WHERE ID_spedizione = ?";

        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idSpedizione);
            ps.executeUpdate();
        }
    }

    // Mapping di una riga del ResultSet in un bean
    private DatiSpedizioneBean mapResultSetToBean(ResultSet rs) throws SQLException {
        DatiSpedizioneBean s = new DatiSpedizioneBean();
        s.setIdSpedizione(rs.getInt("ID_spedizione"));
        s.setIdUtente(rs.getInt("ID_Utente"));
        s.setTelefono(rs.getString("Telefono"));
        s.setNumeroCivico(rs.getString("Numero_civico"));
        s.setVia(rs.getString("Via"));
        s.setCap(rs.getString("Cap"));
        s.setCitta(rs.getString("Citta"));
        s.setProvincia(rs.getString("Provincia"));
        return s;
    }
}