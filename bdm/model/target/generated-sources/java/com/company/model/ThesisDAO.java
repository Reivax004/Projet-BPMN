
package com.company.model;

import java.util.List;
import org.bonitasoft.engine.bdm.dao.BusinessObjectDAO;

public interface ThesisDAO
    extends BusinessObjectDAO
{


    public Thesis findByPersistenceId(Long persistenceId);

    public List<Thesis> findByThesisTitle(String thesisTitle, int startIndex, int maxResults);

    public List<Thesis> findByThesisPlan(String thesisPlan, int startIndex, int maxResults);

    public List<Thesis> findByThesisContent(String thesisContent, int startIndex, int maxResults);

    public List<Thesis> findByPlanComments(String planComments, int startIndex, int maxResults);

    public List<Thesis> findByThesisComments(String thesisComments, int startIndex, int maxResults);

    public List<Thesis> findByIsPlanAproved(Boolean isPlanAproved, int startIndex, int maxResults);

    public List<Thesis> findByIsThesisAproved(Boolean isThesisAproved, int startIndex, int maxResults);

    public List<Thesis> find(int startIndex, int maxResults);

    public Long countForFindByThesisTitle(String thesisTitle);

    public Long countForFindByThesisPlan(String thesisPlan);

    public Long countForFindByThesisContent(String thesisContent);

    public Long countForFindByPlanComments(String planComments);

    public Long countForFindByThesisComments(String thesisComments);

    public Long countForFindByIsPlanAproved(Boolean isPlanAproved);

    public Long countForFindByIsThesisAproved(Boolean isThesisAproved);

    public Long countForFind();

    public Thesis newInstance();

}
