/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.exfinal.backend.logic;

import co.edu.uvpalmira.fpoe.exfinal.backend.dao.EditorialDAO;
import co.edu.uvpalmira.fpoe.exfinal.entities.Editorial;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceUnit;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

/**
 *
 * @author ajvelez
 */
@Named
@ApplicationScoped
public class BussinessLogicImp implements BusinessLogicInterface {
    Editorial editorial = new Editorial();
    // AV-TODO: Cambiar
    @PersistenceUnit(name = "FPOE-PU")
    private EntityManagerFactory emf;

    private EditorialDAO editorialDAO;

    @PostConstruct
    public void init() {
        this.editorialDAO = new EditorialDAO(this.emf);
    }

    @Override
    public List<Editorial> getEditoriales() {
        return this.editorialDAO.findEntities();
    }

    @Override
    public void guardar(Editorial editorial) throws Exception {
                this.editorialDAO.save(editorial);
    }
    @Override
    public Editorial buscarEditorial(Long nit) throws NoResultException, Exception {
        return this.editorialDAO.findByNIT(nit);
    }

}
