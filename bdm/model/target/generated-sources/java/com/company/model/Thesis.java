
package com.company.model;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Version;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;


/**
 * 
 */
@javax.persistence.Entity(name = "Thesis")
@Table(name = "THESIS")
@NamedQueries({
    @NamedQuery(name = "Thesis.findByPersistenceId", query = "SELECT t\nFROM Thesis t\nWHERE t.persistenceId= :persistenceId\n"),
    @NamedQuery(name = "Thesis.findByThesisTitle", query = "SELECT t\nFROM Thesis t\nWHERE t.thesisTitle= :thesisTitle\nORDER BY t.persistenceId"),
    @NamedQuery(name = "Thesis.findByThesisPlan", query = "SELECT t\nFROM Thesis t\nWHERE t.thesisPlan= :thesisPlan\nORDER BY t.persistenceId"),
    @NamedQuery(name = "Thesis.findByThesisContent", query = "SELECT t\nFROM Thesis t\nWHERE t.thesisContent= :thesisContent\nORDER BY t.persistenceId"),
    @NamedQuery(name = "Thesis.findByPlanComments", query = "SELECT t\nFROM Thesis t\nWHERE t.planComments= :planComments\nORDER BY t.persistenceId"),
    @NamedQuery(name = "Thesis.findByThesisComments", query = "SELECT t\nFROM Thesis t\nWHERE t.thesisComments= :thesisComments\nORDER BY t.persistenceId"),
    @NamedQuery(name = "Thesis.findByIsPlanAproved", query = "SELECT t\nFROM Thesis t\nWHERE t.isPlanAproved= :isPlanAproved\nORDER BY t.persistenceId"),
    @NamedQuery(name = "Thesis.findByIsThesisAproved", query = "SELECT t\nFROM Thesis t\nWHERE t.isThesisAproved= :isThesisAproved\nORDER BY t.persistenceId"),
    @NamedQuery(name = "Thesis.find", query = "SELECT t\nFROM Thesis t\nORDER BY t.persistenceId"),
    @NamedQuery(name = "Thesis.countForFindByThesisTitle", query = "SELECT COUNT(t)\nFROM Thesis t\nWHERE t.thesisTitle= :thesisTitle\n"),
    @NamedQuery(name = "Thesis.countForFindByThesisPlan", query = "SELECT COUNT(t)\nFROM Thesis t\nWHERE t.thesisPlan= :thesisPlan\n"),
    @NamedQuery(name = "Thesis.countForFindByThesisContent", query = "SELECT COUNT(t)\nFROM Thesis t\nWHERE t.thesisContent= :thesisContent\n"),
    @NamedQuery(name = "Thesis.countForFindByPlanComments", query = "SELECT COUNT(t)\nFROM Thesis t\nWHERE t.planComments= :planComments\n"),
    @NamedQuery(name = "Thesis.countForFindByThesisComments", query = "SELECT COUNT(t)\nFROM Thesis t\nWHERE t.thesisComments= :thesisComments\n"),
    @NamedQuery(name = "Thesis.countForFindByIsPlanAproved", query = "SELECT COUNT(t)\nFROM Thesis t\nWHERE t.isPlanAproved= :isPlanAproved\n"),
    @NamedQuery(name = "Thesis.countForFindByIsThesisAproved", query = "SELECT COUNT(t)\nFROM Thesis t\nWHERE t.isThesisAproved= :isThesisAproved\n"),
    @NamedQuery(name = "Thesis.countForFind", query = "SELECT COUNT(t)\nFROM Thesis t\n")
})
public class Thesis implements org.bonitasoft.engine.bdm.Entity
{

    @Id
    @GeneratedValue(generator = "default_bonita_seq_generator")
    @GenericGenerator(name = "default_bonita_seq_generator", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator", parameters = {
        @Parameter(name = "sequence_name", value = "hibernate_sequence")
    })
    private Long persistenceId;
    @Version
    private Long persistenceVersion;
    @Column(name = "THESISTITLE", nullable = true, length = 255)
    private String thesisTitle;
    @Column(name = "THESISPLAN", nullable = true, length = 2048)
    private String thesisPlan;
    @Column(name = "THESISCONTENT", nullable = true, length = 255)
    private String thesisContent;
    @Column(name = "PLANCOMMENTS", nullable = true, length = 255)
    private String planComments;
    @Column(name = "THESISCOMMENTS", nullable = true, length = 255)
    private String thesisComments;
    @Column(name = "ISPLANAPROVED", nullable = true)
    private Boolean isPlanAproved;
    @Column(name = "ISTHESISAPROVED", nullable = true)
    private Boolean isThesisAproved;

    public Thesis() {
    }

    public void setPersistenceId(Long persistenceId) {
        this.persistenceId = persistenceId;
    }

    public Long getPersistenceId() {
        return persistenceId;
    }

    public void setPersistenceVersion(Long persistenceVersion) {
        this.persistenceVersion = persistenceVersion;
    }

    public Long getPersistenceVersion() {
        return persistenceVersion;
    }

    public void setThesisTitle(String thesisTitle) {
        this.thesisTitle = thesisTitle;
    }

    public String getThesisTitle() {
        return thesisTitle;
    }

    public void setThesisPlan(String thesisPlan) {
        this.thesisPlan = thesisPlan;
    }

    public String getThesisPlan() {
        return thesisPlan;
    }

    public void setThesisContent(String thesisContent) {
        this.thesisContent = thesisContent;
    }

    public String getThesisContent() {
        return thesisContent;
    }

    public void setPlanComments(String planComments) {
        this.planComments = planComments;
    }

    public String getPlanComments() {
        return planComments;
    }

    public void setThesisComments(String thesisComments) {
        this.thesisComments = thesisComments;
    }

    public String getThesisComments() {
        return thesisComments;
    }

    public void setIsPlanAproved(Boolean isPlanAproved) {
        this.isPlanAproved = isPlanAproved;
    }

    public Boolean isIsPlanAproved() {
        return isPlanAproved;
    }

    public void setIsThesisAproved(Boolean isThesisAproved) {
        this.isThesisAproved = isThesisAproved;
    }

    public Boolean isIsThesisAproved() {
        return isThesisAproved;
    }

}
