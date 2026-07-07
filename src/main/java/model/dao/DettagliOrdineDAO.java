package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.bean.DettaglioOrdineBean;
import util.ConPool;

//DAO per la gestione dei dettagli ordine
public class DettagliOrdineDAO {

	// Recupero di tutti i dettagli associati a un ordine
    public void doSave(DettaglioOrdineBean dettaglio) throws SQLException {
        String sql = "INSERT INTO Dettaglio_Ordine (ID_ordine, ID_prodotto, Quantita, Prezzo_unitario_storico, Iva_storicizzata) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, dettaglio.getIdOrdine());
            ps.setInt(2, dettaglio.getIdProdotto());
            ps.setInt(3, dettaglio.getQuantita());
            ps.setDouble(4, dettaglio.getPrezzoUnitarioStorico());
            ps.setInt(5, dettaglio.getIvaStoricizzata());

            ps.executeUpdate();
        }
    }

    // Recupero di tutti i dettagli associati a un ordine
    public List<DettaglioOrdineBean> doRetrieveByOrdine(int idOrdine) throws SQLException {
        List<DettaglioOrdineBean> lista = new ArrayList<>();
        String sql = "SELECT * FROM Dettaglio_Ordine WHERE ID_ordine = ?";

        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, idOrdine);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapResultSetToBean(rs));
                }
            }
        }
        return lista;
    }

    // Mapping di una riga del ResultSet in un bean
    private DettaglioOrdineBean mapResultSetToBean(ResultSet rs) throws SQLException {
        DettaglioOrdineBean d = new DettaglioOrdineBean();
        d.setIdOrdine(rs.getInt("ID_ordine"));
        d.setIdProdotto(rs.getInt("ID_prodotto"));
        d.setQuantita(rs.getInt("Quantita"));
        d.setPrezzoUnitarioStorico(rs.getDouble("Prezzo_unitario_storico"));
        d.setIvaStoricizzata(rs.getInt("Iva_storicizzata")); 
        return d;
    }
}