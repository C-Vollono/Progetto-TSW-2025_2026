package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.bean.MacrocategoriaBean;
import util.ConPool;

//DAO per la gestione delle macrocategorie
public class MacrocategoriaDAO {

    // Salvataggio di una nuova macrocategoria
    public void doSave(MacrocategoriaBean macro) throws SQLException {
        String sql = "INSERT INTO Macrocategoria (Nome_macro) VALUES (?)";
        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, macro.getNomeMacro());
            ps.executeUpdate();
        }
    }

    // Recupero di una macrocategoria tramite chiave primaria
    public MacrocategoriaBean doRetrieveByKey(int idMacro) throws SQLException {
        String sql = "SELECT * FROM Macrocategoria WHERE ID_macro = ?";
        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idMacro);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToBean(rs);
                }
            }
        }
        return null;
    }

    // Recupero di tutte le macrocategorie
    public List<MacrocategoriaBean> doRetrieveAll() throws SQLException {
        List<MacrocategoriaBean> lista = new ArrayList<>();
        String sql = "SELECT * FROM Macrocategoria";
        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapResultSetToBean(rs));
            }
        }
        return lista;
    }

    // Aggiornamento di una macrocategoria
    public void doUpdate(MacrocategoriaBean macro) throws SQLException {
        String sql = "UPDATE Macrocategoria SET Nome_macro = ? WHERE ID_macro = ?";
        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, macro.getNomeMacro());
            ps.setInt(2, macro.getIdMacro());
            ps.executeUpdate();
        }
    }

    // Eliminazione di una macrocategoria
    public void doDelete(int idMacro) throws SQLException {
        String sql = "DELETE FROM Macrocategoria WHERE ID_macro = ?";
        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idMacro);
            ps.executeUpdate();
        }
    }

    // Mapping di una riga del ResultSet in un bean
    private MacrocategoriaBean mapResultSetToBean(ResultSet rs) throws SQLException {
        MacrocategoriaBean m = new MacrocategoriaBean();
        m.setIdMacro(rs.getInt("ID_macro"));
        m.setNomeMacro(rs.getString("Nome_macro"));
        return m;
    }
}