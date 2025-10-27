package com.example.a24spinnercompleto;

import java.util.ArrayList;
import java.util.List;

public class TeamRepository {

   private final ArrayList<Team> teams;

   public TeamRepository(){
       teams = new ArrayList<>();
       populateTeams();
   }

   public List<Team> getTeams(){
       return teams;
   }

   private void populateTeams(){
       // Mapeo solicitado: drawables 6, 8, 7, 10, 9
       teams.add(new Team("Racing Club", "Avellaneda", "Argentina", 1903, R.drawable.image6));
       teams.add(new Team("SE Palmeiras", "São Paulo", "Brasil", 1914, R.drawable.image8));
       teams.add(new Team("Club Nacional de Football", "Montevideo", "Uruguay", 1899, R.drawable.image7));
       teams.add(new Team("Atlético Nacional", "Medellín", "Colombia", 1947, R.drawable.image10));
       teams.add(new Team("Club Olimpia", "Asunción", "Paraguay", 1902, R.drawable.image9));
   }
}
