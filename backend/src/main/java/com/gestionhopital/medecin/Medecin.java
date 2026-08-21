package com.gestionhopital.medecin;

import jakarta.persistence.*;
import lombok.*;
import com.gestionhopital.servicehospitalier.ServiceHospitalier;
import com.gestionhopital.salle.Salle;
import java.util.List;
import com.gestionhopital.rendezvous.RendezVous;
import com.gestionhopital.dossiermedical.DossierMedical;
import com.gestionhopital.user.User;
import lombok.experimental.SuperBuilder;
@Entity
@Table(name = "medecin")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "dtype")
@DiscriminatorValue("MEDECIN")
@PrimaryKeyJoinColumn
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class Medecin extends User {

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(nullable = false)
    private Boolean status;

    @Column(nullable = false)
    private String specialite;


    // ✅ Champ calculé
    @Transient
    public Integer getNbRendezVous() {
        return rendezVous != null ? rendezVous.size() : 0;
    }

    @ManyToOne
    @JoinColumn(name = "serviceHospitalier_id")
    private ServiceHospitalier serviceHospitalier;

    @ManyToMany
    @JoinTable(name = "medecin_salle",
        joinColumns = @JoinColumn(name = "medecin_id"),
        inverseJoinColumns = @JoinColumn(name = "salle_id"))
    private List<Salle> salles;

    @OneToMany(mappedBy = "medecin")
    private List<RendezVous> rendezVous;

    @OneToOne(mappedBy = "medecin")
    private DossierMedical dossierMedical;

}
