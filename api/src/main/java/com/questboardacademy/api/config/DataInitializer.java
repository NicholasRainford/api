package com.questboardacademy.api.config;

import com.questboardacademy.api.entity.Difficulty;
import com.questboardacademy.api.entity.Quest;
import com.questboardacademy.api.entity.QuestStatus;
import com.questboardacademy.api.repository.QuestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer implements CommandLineRunner{

    @Autowired
    QuestRepository questRepository;
    @Override
    public void run(String... args) throws Exception {
        if (questRepository.count() > 0) return;

        questRepository.save(new Quest(null,
                "Dragon à calmer dans la forêt sombre",
                "Maire d'Eldenwood",
                "Eldenwood",
                450,
                Difficulty.HARD,
                QuestStatus.OPEN,
                true,
                "Un dragon perturbe le commerce local et terrorise les habitants de la région."
        ));

        questRepository.save(new Quest(null,
                "Livraison secrète à la tour de brume",
                "Archiviste royal",
                "Silverkeep",
                120,
                Difficulty.NORMAL,
                QuestStatus.IN_PROGRESS,
                false,
                "Transporter un manuscrit ancien sans attirer l'attention des bandits."
        ));

        questRepository.save(new Quest(null,
                "Escorte d'un alchimiste itinérant",
                "Guilde des herboristes",
                "Mooncliff",
                210,
                Difficulty.EASY,
                QuestStatus.COMPLETED,
                false,
                "Protéger un alchimiste pendant sa tournée dans les villages du nord."
        ));

        questRepository.save(new Quest(null,
                "Enquête sur des disparitions dans les mines",
                "Capitaine Rowan",
                "Stonehaven",
                380,
                Difficulty.HARD,
                QuestStatus.OPEN,
                true,
                "Plusieurs mineurs ont disparu. Une présence inquiétante est signalée sous terre."
        ));

        questRepository.save(new Quest(null,
                "Capture d'un griffon légendaire",
                "Conseil des maîtres",
                "Valoria",
                900,
                Difficulty.LEGENDARY,
                QuestStatus.OPEN,
                false,
                "Observer, localiser puis neutraliser un griffon extrêmement rare."
        ));

        questRepository.save(new Quest(null,
                "Protection du festival des lanternes",
                "Mairie de Dawnfall",
                "Dawnfall",
                160,
                Difficulty.NORMAL,
                QuestStatus.IN_PROGRESS,
                false,
                "Assurer la sécurité du festival et prévenir tout sabotage."
        ));


    }
}
