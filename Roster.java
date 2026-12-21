public class Roster {
    
    StatSheet[] NBAteamA = {
        new StatSheet("Jrue Holiday", 12.5, 5.4, 4.8, 0.8, 0.9),
        new StatSheet("Derrick White", 15.2, 4.2, 5.2, 1.2, 1),
        new StatSheet("Jaylen Brown", 23, 5.5, 3.6, 0.5, 1.2),
        new StatSheet("Jayson Tatum", 26.9, 8.1, 4.9, 0.6, 1),
        new StatSheet("Kristaps Porzingis", 20.1, 7.2, 2, 1.9, 0.7)
    };

    StatSheet[] NBAteamB = {
        new StatSheet("Luka Doncic", 33.9, 9.2, 9.8, 0.5, 1.4),
        new StatSheet("Kyrie Irving", 25.6, 5, 5.2, 0.5, 1.3),
        new StatSheet("Derrick Jones Jr.", 8.6, 3.3, 1, 0.7, 0.7),
        new StatSheet("P.J Washington", 12.9, 5.6, 1.9, 0.8, 1),
        new StatSheet("Daniel Gafford", 11, 7.6, 1.6, 2.1, 0.9)
    };

    StatSheet[] NBAteamC = {
        new StatSheet("Tyrese Haliburton", 20.1, 3.9, 10.9, 0.7, 1.2),
        new StatSheet("Andrew Nembhard", 9.2, 2.1, 4.1, 0.1, 0.9),
        new StatSheet("Aaron Nesmith", 12.2, 3.8, 1.5, 0.7, 0.9),
        new StatSheet("Pascal Siakam", 21.7, 7.1, 4.3, 0.3, 0.8),
        new StatSheet("Myles Turner", 17.1, 6.9, 1.3, 1.9, 0.5)
    };

    StatSheet[] NBAteamD = {
        new StatSheet("Mike Conley", 11.4, 2.9, 5.9, 0.2, 1.2),
        new StatSheet("Anthony Edwards", 25.9, 5.4, 5.1, 0.5, 1.3),
        new StatSheet("Jaden Mcdaniels", 10.1, 3.1, 1.4, 0.6, 0.9),
        new StatSheet("Karl Anthony Towns", 21.8, 8.3, 3, 0.7, 0.7),
        new StatSheet("Rudy Gobert", 14, 12.9, 1.3, 2.1, 0.7)
    };

    StatSheet[] NBAteamE = {
        new StatSheet("Shai Gilgeous Alexander", 30.1, 5.5, 6.2, 0.9, 2),
        new StatSheet("Josh Giddey", 12.3, 6.4, 4.8, 0.6, 0.6),
        new StatSheet("Lu Dort", 10.9, 3.6, 1.4, 0.6, 0.9),
        new StatSheet("Jalen Williams", 19.1, 4, 4.5, 0.6, 1.1),
        new StatSheet("Chet Holmgren", 16.5, 7.9, 2.4, 2.3, 0.6)
    };

    public static String getHeadCoach(String teamName) {
        switch (teamName) {
            case "Celtics":
                return "Joe Mazulla";
            case "Mavericks":
                return "Jason Kidd";
            case "Pacers":
                return "Rick Carlisle";
            case "Timberwolves":
                return "Chris Finch";
            case "Thunder":
                return "Mark Daigneault";
            case "USA":
                return "Steve Kerr";
            case "France":
                return "Vincent Collet";
            case "Serbia":
                return "Svetislav Pešić";
            case "Canada":
                return "Jordi Fernandez";
            case "Germany":
                return "Gordon Herbert";
            case "Olympiacos":
                return "Georgios Bartzokas";
            case "Valencia Basket":
                return "Pedro Martínez";
            case "Fenerbahce":
                return "Sarunas Jasikevicius";
            case "Dubai Basketball":
                return "Jurica Golemac";
            case "Partizan":
                return "Zeljko Obradovic";
            default:
                return null;
        }
    }

    StatSheet[] USA = {
            new StatSheet("Jalen Brunson", 11, 3, 4, .4, 0),
            new StatSheet("Anthony Edwards", 19, 5, 3, 1, .5),
            new StatSheet("Mikal Bridges", 13, 4, 1.8, 1, .9),
            new StatSheet("Brandom Ingram", 6, 3, 3, .2, .3),
            new StatSheet("Jaren Jackson Jr.", 8, 3, .9, .9, .9)
    };

    StatSheet[] France = {
            new StatSheet("Evan Fournier", 14, 2, 5, .2, 0),
            new StatSheet("Nando De Colo", 8, 3, 4, .6, 0),
            new StatSheet("Nicolas Batum", 6, 3, 2, 1, 2),
            new StatSheet("Guerschon Yabusele", 11, 3, 2, 1, .6),
            new StatSheet("Rudy Gobert", 11, 8, 1, 1, 2)
    };

    StatSheet[] Serbia = {
            new StatSheet("Stefan Jovic", 6, 6, 2, 1, 0),
            new StatSheet("Bogdan Bogdanovic", 19, 3, 5, 2, .4),
            new StatSheet("Ognjen Dobric", 8, 8, 1, 1, .3),
            new StatSheet("Nikola Jovic", 10, 3, 2, .4, .1),
            new StatSheet("Nikola Milutinov", 12, 8, 2, .6, .6)

    };

    StatSheet[] Canada = {
            new StatSheet("Shai Gilgeous-Alexander", 24, 6, 1.6, .4, 1.4),
            new StatSheet("Rj Barret", 16, 5, 2, .6, 0),
            new StatSheet("Dillon Brooks", 15, 3, 3, 2, 1),
            new StatSheet("Kelly Olynyk", 11, 5, 3, .3, .6),
            new StatSheet("Dwight Powell", 5, 4, 1, .9, .4)

    };

    StatSheet[] Germany = {
            new StatSheet("Dennis Schroader", 19, 6, 2, 1, .4),
            new StatSheet("Andreas Obst", 10, 1, 2, .4, 0),
            new StatSheet("Franz Wagner", 16, 6, 3, .8, 0),
            new StatSheet("Johannes Voigtmann", 5, 6, 3, .9, .5),
            new StatSheet("Daniel Thies", 11, 5, 2, .8, .6)

    };

       StatSheet[] Olympiacos_Greece = {
        new StatSheet("Thomas Walkup", 5.3, 2.6, 5.7, 0.9, 0.0),
        new StatSheet("Tyler Dorsey", 15.9, 2.3, 2.6, 0.7, 0.1),
        new StatSheet("Evan Fournier",11.6, 2.1, 2.9, 0.8, 0.1),
        new StatSheet("Sasha Vezenkov", 19.0, 6.4, 1.2, 0.6, 0.1),
        new StatSheet("Nikola Milutinov", 10.2, 7.2, 1.4, 0.6, 0.6)
    
    };

       StatSheet[] Valencia_Basket_Spain = {
        new StatSheet("Jean Montero", 14.4, 3.0, 4.8, 1.1, 0.3),
        new StatSheet("Brancou Badio", 11.2, 2.6, 2.3, 0.6, 0.2),
        new StatSheet("Kameron Taylor", 11.8, 4.5, 2.1, 0.9, 0.3),
        new StatSheet("Jaime Pradilla", 6.8, 4.1, 1.9, 0.6, 0.1),
        new StatSheet("Nate Reuvers", 10.4, 3.3, 0.4, 0.5, 0.7)
    
    };
    
       StatSheet[] Fenerbahce_Turkey = {
        new StatSheet("Wade Baldwin IV", 14.0, 3.2, 5.5, 0.7, 0.4),
        new StatSheet("Devon Hall", 8.3, 2.9, 2.6, 0.5, 0.1),
        new StatSheet("Tarik Biberovic", 11.3, 3.0, 1.3, 0.4, 0.1),
        new StatSheet("Nicolo Melli", 7.3, 5.7, 1.6, 0.8, 0.5),
        new StatSheet("Khem Birch", 3.9, 4.0, 0.4, 0.3, 0.4)
    
    };
    
       StatSheet[] Dubai_Baseketball_UAE = {
        new StatSheet("Mckinley Wright", 12.7, 2.7, 6.1, 1.0, 0.2),
        new StatSheet("Dzanan Musa", 14.3, 3.7, 3.2, 0.5, 0.2),
        new StatSheet("Dwayne Bacon", 16.2, 4.1, 2.4, 0.8, 0.2),
        new StatSheet("Filip Petrusev", 11.6, 4.8, 1.5, 0.6, 0.4),
        new StatSheet("Mfiondu Kabengele", 14.2, 6.1, 1.2, 0.7, 0.7)
    
    };
    
       StatSheet[] Partizan_Serbia = {
        new StatSheet("Carlik Jones", 15.3, 3.1, 4.6, 0.8, 0.3),
        new StatSheet("Sterling Brown", 13.7, 2.8, 2.3, 0.9, 0.2),
        new StatSheet("Issac Bonga", 9.9, 5.6, 1.5, 0.9, 0.5),
        new StatSheet("Dylan Osetkowski", 7.2, 2.9, 1.0, 1.0, 0.1),
        new StatSheet("Tyrique Jones", 10.6, 6.1, 2.1, 1.2, 0.16)
    
    };

}
