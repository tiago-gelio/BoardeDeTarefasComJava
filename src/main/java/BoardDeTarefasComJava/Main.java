package BoardDeTarefasComJava;


import BoardDeTarefasComJava.persistence.migration.MigrationStrategy;
import BoardDeTarefasComJava.ui.MainMenu;

import java.sql.SQLException;

import static BoardDeTarefasComJava.persistence.config.ConnectionConfig.getConnection;


public class Main {

  public static void main(String[] args) throws SQLException {
    try (var connection = getConnection()) {
      new MigrationStrategy(connection).executeMigration();
    }

    new MainMenu().execute();
  }
}
