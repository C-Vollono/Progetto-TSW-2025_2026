package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.bean.MicrocategoriaBean;
import util.ConPool;

//DAO per la gestione delle microcategorie
public class MicrocategoriaDAO {

    // Salvataggio di una nuova microcategoria
    public void doSave(MicrocategoriaBean micro) throws SQLException {
        String sql = "INSERT INTO Microcategoria (Nome_micro, ID_macro) VALUES (?, ?)";
        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, micro.getNomeMicro());
            ps.setInt(2, micro.getIdMacro());
            ps.executeUpdate();
        }
    }

    // Recupero di una microcategoria tramite chiave primaria
    public MicrocategoriaBean doRetrieveByKey(int idMicro) throws SQLException {
        String sql = "SELECT * FROM Microcategoria WHERE ID_micro = ?";
        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idMicro);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToBean(rs);
                }
            }
        }
        return null;
    }

    // Recupero delle microcategorie associate a una macrocategoria 
    public List<MicrocategoriaBean> doRetrieveByMacro(int idMacro) throws SQLException {
        List<MicrocategoriaBean> lista = new ArrayList<>();
        String sql = "SELECT * FROM Microcategoria WHERE ID_macro = ?";
        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idMacro);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapResultSetToBean(rs));
                }
            }
        }
        return lista;
    }
    
    // Recupero di tutte le microcategorie
    public List<MicrocategoriaBean> doRetrieveAll() throws SQLException {
        List<MicrocategoriaBean> lista = new ArrayList<>();
        String sql = "SELECT * FROM Microcategoria";
        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapResultSetToBean(rs));
            }
        }
        return lista;
    }
    
    // Aggiornamento di una microcategoria
    public void doUpdate(MicrocategoriaBean micro) throws SQLException {
        String sql = "UPDATE Microcategoria SET Nome_micro = ?, ID_macro = ? WHERE ID_micro = ?";
        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, micro.getNomeMicro());
            ps.setInt(2, micro.getIdMacro());
            ps.setInt(3, micro.getIdMicro());
            ps.executeUpdate();
        }
    }
    
    // Eliminazione di una microcategoria
    public void doDelete(int idMicro) throws SQLException {
        String sql = "DELETE FROM Microcategoria WHERE ID_micro = ?";
        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idMicro);
            ps.executeUpdate();
        }
    }
    
    // Mapping di una riga del ResultSet in un bean
    private MicrocategoriaBean mapResultSetToBean(ResultSet rs) throws SQLException {
        MicrocategoriaBean m = new MicrocategoriaBean();
        m.setIdMicro(rs.getInt("ID_micro"));
        m.setNomeMicro(rs.getString("Nome_micro"));
        m.setIdMacro(rs.getInt("ID_macro"));
        return m;
    }
}