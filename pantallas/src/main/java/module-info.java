module utng.gtid.jjcm {
    requires javafx.controls;
    requires javafx.fxml;

    opens utng.gtid.jjcm to javafx.fxml;
    exports utng.gtid.jjcm;
}
