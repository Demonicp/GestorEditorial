/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.exfinal.frontend.controller;

import co.edu.uvpalmira.fpoe.exfinal.entities.Editorial;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import co.edu.uvpalmira.fpoe.exfinal.backend.logic.BusinessLogicInterface;
import jakarta.ejb.ObjectNotFoundException;
import jakarta.persistence.NoResultException;

/**
 *
 * @author ajvelez
 */
@Named(value = "edctrl")
@SessionScoped
public class EditorialController implements Serializable {

    @Inject
    private BusinessLogicInterface logic;
    
    Editorial editorial = new Editorial();

    public BusinessLogicInterface getLogic() {
        return logic;
    }

    public Editorial getEditorial() {
        return editorial;
    }

    public void setLogic(BusinessLogicInterface logic) {
        this.logic = logic;
    }

    public void setEditorial(Editorial editorial) {
        this.editorial = editorial;
    }
 
    public List<Editorial>getEditoriales(){
       return this.logic.getEditoriales();   
   }       
       
    public void manejadorCancelarEditorial(){
        this.editorial= new Editorial();
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("formulario borrado"));
    }
    
       public void buscarEditorialManejador() throws Exception{
       try{
           this.editorial=this.logic.buscarEditorial(editorial.getNit());
       }catch(ObjectNotFoundException exc){
           Logger.getLogger(EditorialController.class.getName()).log(Level.SEVERE, null,exc);
 
       }   
   }
    
    
    public void manejadorGuardarEditorial(){
     try{
           this.logic.guardar(this.editorial);
           FacesContext.getCurrentInstance().addMessage("",new FacesMessage("el producto"+this.editorial.getNombre()+"fue guardado"));
           this.editorial= new Editorial();
     }catch(Exception  exc){
           Logger.getLogger(EditorialController.class.getName()).log(Level.SEVERE, null,exc);  
       }
     
     
 }
}


