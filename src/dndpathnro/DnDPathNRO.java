/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package dndpathnro;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Image;
import javax.swing.*;

/**
 * Gestor de Jugador - Diseño de Interfaces
 * @author Nereida Rodríguez Orenes 2ºDAM
 */
public class DnDPathNRO extends javax.swing.JFrame {
    //atributos y variables globales
     private JMenuBar configMenuBar;
     private JMenu menuDificulty;
     private JMenu menuSound;
     private ImageIcon iconCharacter;
     private ImageIcon scaledCharacter;
     private String charBasics;
     private int progressValue = 0; //inicializado para progressBar
     private String[] charRoutes = {
        "/multimedia/sythiel-healing.png",
        "/multimedia/aasimar.jpg",
        "/multimedia/ranger.jpg"
     };
     private int indexChar;

    public ImageIcon getIconCharacter() {
        return iconCharacter;
    }
    public void setIconCharacter(ImageIcon iconCharacter) {
        this.iconCharacter = iconCharacter;
    }
    public ImageIcon getScaledCharacter() {
        return scaledCharacter;
    }
    public void setScaledCharacter(ImageIcon scaledCharacter) {
        this.scaledCharacter = scaledCharacter;
    }
    public String getCharBasics() {
        return charBasics;
    }
    public void setCharBasics(String charBasics) {
        this.charBasics = charBasics;
    }
    public int getProgressValue() {
        return progressValue;
    }
    public void setProgressValue(int progressValue) {
        this.progressValue = progressValue;
    }
    
     
    /**
     * Creates new form DnDPathNRO
     */
    public DnDPathNRO() {
        initComponents();
        //MENÚ PESTAÑA CONFIGURACIÓN 
        /*Al arrastrar desde la paleta de componentes un JMenuBar, NetBeans lo ajusta a la ventana, no a la pestaña deseada (configuración)
        así que la voy a crear con código. Sus submenús y las opciones (JRadioButtonMenuItem y JCheckBoxMenuItem) también*/
       configMenuBar = new JMenuBar();

       //SUBMENÚ DIFICULTAD
       menuDificulty = new JMenu("Dificultad");

       //Crear radio buttons (por defecto la dificultad será normal)
       JRadioButtonMenuItem rbEasy   = new JRadioButtonMenuItem("Fácil");
       JRadioButtonMenuItem rbNormal  = new JRadioButtonMenuItem("Normal", true);
       JRadioButtonMenuItem rbDifficult = new JRadioButtonMenuItem("Difícil");

       //Agrupar en button group y añadir al menú
       ButtonGroup bgDificulty = new ButtonGroup();
       bgDificulty.add(rbEasy);
       bgDificulty.add(rbNormal);
       bgDificulty.add(rbDifficult);

       menuDificulty.add(rbEasy);
       menuDificulty.add(rbNormal);
       menuDificulty.add(rbDifficult);

       //SUBMENÚ SONIDO
       menuSound = new JMenu("Sonido");

       //Crear checkbox (por defecto habrá sonido)
       JCheckBoxMenuItem cbSound = new JCheckBoxMenuItem("Activar sonido");
       cbSound.setSelected(true);

       menuSound.add(cbSound);

       //Añadir los submenús a la barra
       configMenuBar.add(menuDificulty);
       configMenuBar.add(menuSound);

       /*Poner un BorderLayout en tbConfiguration (por consejo de la IA, ya que divide la pestaña en 5 zonas y eso ayuda a que no se superponga al contenido mejor que Absolute)
       y especificar la barra arriba (north)*/
       tbConfiguration.setLayout(new BorderLayout());
       tbConfiguration.add(configMenuBar, BorderLayout.NORTH);
       
       //GESTIÓN DE IMÁGENES (conseguir, escalar al label y añadir)
       indexChar = 0;
       setIconCharacter(new ImageIcon(getClass().getResource("/multimedia/sythiel-healing.png")));
       setScaledCharacter(new ImageIcon(iconCharacter.getImage().getScaledInstance(lbImgChar.getWidth(), lbImgChar.getHeight(), Image.SCALE_SMOOTH)));
       lbImgChar.setIcon(scaledCharacter);
       
       
       //GESTIÓN DE RADIOBUTTONS DE CLASE
       /*Se supone que, para que el proyecto sea escalable, es más limpio usar la propiedad Action Command que un switch o una cascada de if, 
       porque es un identificador interno inmutable(según me ha explicado la IA)*/
       rbWarrior.setActionCommand("Guerrero");
       rbDruid.setActionCommand("Druida");
       rbWizard.setActionCommand("Mago");
       rbRogue.setActionCommand("Picaro");
       rbRanger.setActionCommand("Explorador");
       rbCleric.setActionCommand("Clerigo");
       
       //MODALES TRADUCIDAS
       UIManager.put("OptionPane.yesButtonText", "Sí");
       UIManager.put("OptionPane.noButtonText", "No");
       UIManager.put("OptionPane.cancelButtonText", "Cancelar");
       UIManager.put("OptionPane.okButtonText", "Aceptar");
       
       //HALOS FEOS DEL HOVER/FOCUS DEL TOOLBAR (no funciona, preguntar a Laura)
       btnSave.setFocusPainted(false);
       btnReboot.setFocusPainted(false);
       btnExit.setFocusPainted(false);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bgClass = new javax.swing.ButtonGroup();
        paneBackground = new javax.swing.JPanel();
        lbTitle = new javax.swing.JLabel();
        tpMain = new javax.swing.JTabbedPane();
        tbCharacter = new javax.swing.JPanel();
        lbImgChar = new javax.swing.JLabel();
        tfName = new javax.swing.JTextField();
        pwAccess = new javax.swing.JPasswordField();
        spAge = new javax.swing.JSpinner();
        rbWarrior = new javax.swing.JRadioButton();
        rbWizard = new javax.swing.JRadioButton();
        rbRanger = new javax.swing.JRadioButton();
        rbDruid = new javax.swing.JRadioButton();
        rbRogue = new javax.swing.JRadioButton();
        rbCleric = new javax.swing.JRadioButton();
        cbxSpecies = new javax.swing.JComboBox<>();
        btnCreateCharacter = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        taSummary = new javax.swing.JTextArea();
        lbName = new javax.swing.JLabel();
        lbPassword = new javax.swing.JLabel();
        lbAge = new javax.swing.JLabel();
        lbClass = new javax.swing.JLabel();
        lbSpecies = new javax.swing.JLabel();
        lbSummaryCharacter = new javax.swing.JLabel();
        btnChgChar = new javax.swing.JButton();
        tbProgress = new javax.swing.JPanel();
        pbExperience = new javax.swing.JProgressBar();
        jScrollPane2 = new javax.swing.JScrollPane();
        lstMission = new javax.swing.JList<>();
        btnLevelUp = new javax.swing.JButton();
        btnAcceptMission = new javax.swing.JButton();
        tgbBattleMode = new javax.swing.JToggleButton();
        lbMission = new javax.swing.JLabel();
        spStatComment = new javax.swing.JSplitPane();
        pneStats = new javax.swing.JPanel();
        lbSplitDif = new javax.swing.JLabel();
        paneComment = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        taCommentMission = new javax.swing.JTextArea();
        btnPersonalMission = new javax.swing.JButton();
        tbConfiguration = new javax.swing.JPanel();
        tbConfig = new javax.swing.JToolBar();
        btnSave = new javax.swing.JButton();
        btnReboot = new javax.swing.JButton();
        btnExit = new javax.swing.JButton();
        spHistory = new javax.swing.JScrollPane();
        paneInScroll = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        taSummaryCMissions = new javax.swing.JTextArea();
        cbMelee = new javax.swing.JCheckBox();
        cbDistance = new javax.swing.JCheckBox();
        cbMagic = new javax.swing.JCheckBox();
        lbHistoryCompleted = new javax.swing.JLabel();
        lbCombatType = new javax.swing.JLabel();
        lbBGGeneral = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("DnDPath");

        paneBackground.setBackground(new java.awt.Color(245, 191, 131));

        lbTitle.setFont(new java.awt.Font("Playbill", 0, 48)); // NOI18N
        lbTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbTitle.setText("Dungeons And Dragons Path");

        tpMain.setBackground(new java.awt.Color(255, 153, 51));

        tbCharacter.setBackground(new java.awt.Color(255, 229, 204));

        lbImgChar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbImgChar.setText("imagen del personaje");

        bgClass.add(rbWarrior);
        rbWarrior.setSelected(true);
        rbWarrior.setText("Guerrero");

        bgClass.add(rbWizard);
        rbWizard.setText("Mago");

        bgClass.add(rbRanger);
        rbRanger.setText("Explorador");
        rbRanger.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbRangerActionPerformed(evt);
            }
        });

        bgClass.add(rbDruid);
        rbDruid.setText("Druida");

        bgClass.add(rbRogue);
        rbRogue.setText("Pícaro");

        bgClass.add(rbCleric);
        rbCleric.setText("Clérigo");

        cbxSpecies.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Elfo", "Drow", "Humano", "Tiefling", "Semielfo", "Semidrow", "Enano", "Gnomo", "Githyanki", "Semiorco" }));

        btnCreateCharacter.setBackground(new java.awt.Color(51, 153, 0));
        btnCreateCharacter.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCreateCharacter.setForeground(new java.awt.Color(255, 255, 255));
        btnCreateCharacter.setText("Crear");
        btnCreateCharacter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreateCharacterActionPerformed(evt);
            }
        });

        taSummary.setEditable(false);
        taSummary.setColumns(20);
        taSummary.setRows(5);
        jScrollPane1.setViewportView(taSummary);

        lbName.setText("Nombre:");

        lbPassword.setText("Contraseña:");

        lbAge.setText("Edad:");

        lbClass.setText("Clase:");

        lbSpecies.setText("Raza:");

        lbSummaryCharacter.setText("Resumen del personaje:");

        btnChgChar.setText("Cambiar PJ");
        btnChgChar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChgCharActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout tbCharacterLayout = new javax.swing.GroupLayout(tbCharacter);
        tbCharacter.setLayout(tbCharacterLayout);
        tbCharacterLayout.setHorizontalGroup(
            tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tbCharacterLayout.createSequentialGroup()
                .addGroup(tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(tbCharacterLayout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(lbImgChar, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(tbCharacterLayout.createSequentialGroup()
                        .addGap(112, 112, 112)
                        .addComponent(btnChgChar)))
                .addGap(63, 63, 63)
                .addGroup(tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(tbCharacterLayout.createSequentialGroup()
                        .addGroup(tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbName)
                            .addComponent(lbPassword)
                            .addComponent(lbAge))
                        .addGap(37, 37, 37)
                        .addGroup(tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(tbCharacterLayout.createSequentialGroup()
                                .addComponent(btnCreateCharacter)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(tbCharacterLayout.createSequentialGroup()
                                .addGroup(tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(tfName)
                                    .addComponent(pwAccess, javax.swing.GroupLayout.DEFAULT_SIZE, 118, Short.MAX_VALUE)
                                    .addComponent(spAge))
                                .addGap(46, 46, 46)
                                .addGroup(tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(rbWarrior)
                                    .addComponent(rbWizard)
                                    .addComponent(rbRanger)
                                    .addComponent(lbClass))
                                .addGap(18, 18, 18)
                                .addGroup(tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(tbCharacterLayout.createSequentialGroup()
                                        .addGroup(tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(tbCharacterLayout.createSequentialGroup()
                                                .addGap(2, 2, 2)
                                                .addComponent(rbCleric))
                                            .addComponent(rbRogue))
                                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, tbCharacterLayout.createSequentialGroup()
                                        .addComponent(rbDruid)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lbSpecies)
                                            .addComponent(cbxSpecies, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(64, 64, 64))))))
                    .addGroup(tbCharacterLayout.createSequentialGroup()
                        .addGroup(tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 593, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbSummaryCharacter))
                        .addGap(0, 56, Short.MAX_VALUE))))
        );
        tbCharacterLayout.setVerticalGroup(
            tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tbCharacterLayout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addGroup(tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(tbCharacterLayout.createSequentialGroup()
                        .addGroup(tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbClass)
                            .addComponent(lbSpecies))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rbWarrior)
                            .addComponent(rbDruid)
                            .addComponent(cbxSpecies, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rbWizard)
                            .addComponent(rbRogue))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                    .addGroup(tbCharacterLayout.createSequentialGroup()
                        .addGroup(tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tfName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbName))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(pwAccess, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbPassword))
                        .addGap(13, 13, 13)))
                .addGroup(tbCharacterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbRanger)
                    .addComponent(rbCleric)
                    .addComponent(spAge, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbAge))
                .addGap(64, 64, 64)
                .addComponent(btnCreateCharacter)
                .addGap(19, 19, 19)
                .addComponent(lbSummaryCharacter)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(41, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, tbCharacterLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lbImgChar, javax.swing.GroupLayout.PREFERRED_SIZE, 366, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnChgChar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        tpMain.addTab("Personaje", tbCharacter);

        tbProgress.setBackground(new java.awt.Color(255, 229, 204));

        pbExperience.setBackground(new java.awt.Color(255, 255, 255));
        pbExperience.setForeground(new java.awt.Color(255, 153, 51));

        lstMission.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "El dragón de Phandalin", "La carta de Lord Kemmont", "Desastre en Waterdeep", "Nigromancia en Luskan", "El lich de Guardaluna", "Entrega en Neverwinter", "Boblin el Goblin", "El tesoro del enano", "Setas del Underdark", "Mago desaparecido", "Una banda peculiar" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane2.setViewportView(lstMission);

        btnLevelUp.setText("Subir Nivel");
        btnLevelUp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLevelUpActionPerformed(evt);
            }
        });

        btnAcceptMission.setBackground(new java.awt.Color(51, 153, 0));
        btnAcceptMission.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnAcceptMission.setForeground(new java.awt.Color(255, 255, 255));
        btnAcceptMission.setText("Aceptar Misión");
        btnAcceptMission.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAcceptMissionActionPerformed(evt);
            }
        });

        tgbBattleMode.setText("Modo Batalla");
        tgbBattleMode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tgbBattleModeActionPerformed(evt);
            }
        });

        lbMission.setText("Misión actual: ");

        spStatComment.setBackground(new java.awt.Color(255, 229, 204));
        spStatComment.setDividerLocation(200);
        spStatComment.setPreferredSize(new java.awt.Dimension(400, 146));

        pneStats.setBackground(new java.awt.Color(255, 255, 255));
        pneStats.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 153, 51)));
        pneStats.setMaximumSize(new java.awt.Dimension(200, 200));
        pneStats.setMinimumSize(new java.awt.Dimension(100, 100));

        lbSplitDif.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout pneStatsLayout = new javax.swing.GroupLayout(pneStats);
        pneStats.setLayout(pneStatsLayout);
        pneStatsLayout.setHorizontalGroup(
            pneStatsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pneStatsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbSplitDif, javax.swing.GroupLayout.DEFAULT_SIZE, 186, Short.MAX_VALUE)
                .addContainerGap())
        );
        pneStatsLayout.setVerticalGroup(
            pneStatsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pneStatsLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lbSplitDif)
                .addContainerGap(130, Short.MAX_VALUE))
        );

        spStatComment.setLeftComponent(pneStats);

        paneComment.setBackground(new java.awt.Color(255, 255, 255));
        paneComment.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 153, 51)));
        paneComment.setMaximumSize(new java.awt.Dimension(200, 200));

        jScrollPane3.setMaximumSize(new java.awt.Dimension(234, 86));
        jScrollPane3.setMinimumSize(new java.awt.Dimension(50, 50));

        taCommentMission.setEditable(false);
        taCommentMission.setColumns(20);
        taCommentMission.setRows(5);
        jScrollPane3.setViewportView(taCommentMission);

        javax.swing.GroupLayout paneCommentLayout = new javax.swing.GroupLayout(paneComment);
        paneComment.setLayout(paneCommentLayout);
        paneCommentLayout.setHorizontalGroup(
            paneCommentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paneCommentLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 295, Short.MAX_VALUE)
                .addContainerGap())
        );
        paneCommentLayout.setVerticalGroup(
            paneCommentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paneCommentLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 132, Short.MAX_VALUE)
                .addContainerGap())
        );

        spStatComment.setRightComponent(paneComment);

        btnPersonalMission.setText("Personalizada");
        btnPersonalMission.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPersonalMissionActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout tbProgressLayout = new javax.swing.GroupLayout(tbProgress);
        tbProgress.setLayout(tbProgressLayout);
        tbProgressLayout.setHorizontalGroup(
            tbProgressLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tbProgressLayout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addGroup(tbProgressLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(tbProgressLayout.createSequentialGroup()
                        .addGroup(tbProgressLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(tbProgressLayout.createSequentialGroup()
                                .addComponent(btnPersonalMission)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 120, Short.MAX_VALUE)
                                .addComponent(btnAcceptMission))
                            .addGroup(tbProgressLayout.createSequentialGroup()
                                .addComponent(lbMission, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(81, 81, 81))
                            .addComponent(jScrollPane2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(spStatComment, javax.swing.GroupLayout.PREFERRED_SIZE, 514, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnLevelUp)
                    .addComponent(pbExperience, javax.swing.GroupLayout.PREFERRED_SIZE, 894, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tgbBattleMode))
                .addContainerGap(48, Short.MAX_VALUE))
        );
        tbProgressLayout.setVerticalGroup(
            tbProgressLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tbProgressLayout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(pbExperience, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnLevelUp)
                .addGap(18, 18, 18)
                .addGroup(tbProgressLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(spStatComment, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(tbProgressLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAcceptMission)
                    .addComponent(btnPersonalMission))
                .addGap(39, 39, 39)
                .addComponent(lbMission)
                .addGap(29, 29, 29)
                .addComponent(tgbBattleMode)
                .addContainerGap(124, Short.MAX_VALUE))
        );

        tpMain.addTab("Progreso", tbProgress);

        tbConfiguration.setBackground(new java.awt.Color(255, 229, 204));

        tbConfig.setBackground(new java.awt.Color(255, 153, 51));
        tbConfig.setRollover(true);

        btnSave.setBackground(new java.awt.Color(51, 153, 0));
        btnSave.setForeground(new java.awt.Color(255, 255, 255));
        btnSave.setText("Guardar");
        btnSave.setFocusable(false);
        btnSave.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnSave.setOpaque(true);
        btnSave.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });
        tbConfig.add(btnSave);

        btnReboot.setBackground(new java.awt.Color(255, 0, 0));
        btnReboot.setForeground(new java.awt.Color(255, 255, 255));
        btnReboot.setText("Reiniciar");
        btnReboot.setToolTipText("");
        btnReboot.setFocusable(false);
        btnReboot.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnReboot.setOpaque(true);
        btnReboot.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnReboot.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRebootActionPerformed(evt);
            }
        });
        tbConfig.add(btnReboot);

        btnExit.setText("Borrar tipo");
        btnExit.setFocusable(false);
        btnExit.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnExit.setOpaque(true);
        btnExit.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnExit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExitActionPerformed(evt);
            }
        });
        tbConfig.add(btnExit);

        taSummaryCMissions.setEditable(false);
        taSummaryCMissions.setColumns(20);
        taSummaryCMissions.setRows(5);
        jScrollPane4.setViewportView(taSummaryCMissions);

        javax.swing.GroupLayout paneInScrollLayout = new javax.swing.GroupLayout(paneInScroll);
        paneInScroll.setLayout(paneInScrollLayout);
        paneInScrollLayout.setHorizontalGroup(
            paneInScrollLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, paneInScrollLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 255, Short.MAX_VALUE)
                .addContainerGap())
        );
        paneInScrollLayout.setVerticalGroup(
            paneInScrollLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paneInScrollLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 212, Short.MAX_VALUE)
                .addContainerGap())
        );

        spHistory.setViewportView(paneInScroll);

        cbMelee.setText("Melee");

        cbDistance.setText("Distancia");

        cbMagic.setText("Magia");

        lbHistoryCompleted.setText("Historial de misiones completadas:");

        lbCombatType.setText("Tipo(s) de combate:");

        javax.swing.GroupLayout tbConfigurationLayout = new javax.swing.GroupLayout(tbConfiguration);
        tbConfiguration.setLayout(tbConfigurationLayout);
        tbConfigurationLayout.setHorizontalGroup(
            tbConfigurationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tbConfigurationLayout.createSequentialGroup()
                .addGap(357, 357, 357)
                .addGroup(tbConfigurationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(tbConfigurationLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(tbConfig, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(141, 141, 141)
                        .addComponent(lbCombatType, javax.swing.GroupLayout.PREFERRED_SIZE, 293, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(124, 124, 124))
                    .addGroup(tbConfigurationLayout.createSequentialGroup()
                        .addGroup(tbConfigurationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(tbConfigurationLayout.createSequentialGroup()
                                .addComponent(cbMelee)
                                .addGap(18, 18, 18)
                                .addComponent(cbDistance)
                                .addGap(18, 18, 18)
                                .addComponent(cbMagic))
                            .addComponent(spHistory, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbHistoryCompleted))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        tbConfigurationLayout.setVerticalGroup(
            tbConfigurationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tbConfigurationLayout.createSequentialGroup()
                .addGap(106, 106, 106)
                .addGroup(tbConfigurationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lbCombatType, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(tbConfig, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addGroup(tbConfigurationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbMelee)
                    .addComponent(cbDistance)
                    .addComponent(cbMagic))
                .addGap(36, 36, 36)
                .addGroup(tbConfigurationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(tbConfigurationLayout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(spHistory, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lbHistoryCompleted))
                .addContainerGap(67, Short.MAX_VALUE))
        );

        tpMain.addTab("Configuración", tbConfiguration);

        javax.swing.GroupLayout paneBackgroundLayout = new javax.swing.GroupLayout(paneBackground);
        paneBackground.setLayout(paneBackgroundLayout);
        paneBackgroundLayout.setHorizontalGroup(
            paneBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paneBackgroundLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(tpMain, javax.swing.GroupLayout.PREFERRED_SIZE, 989, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, paneBackgroundLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lbTitle)
                .addGap(348, 348, 348))
            .addGroup(paneBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lbBGGeneral, javax.swing.GroupLayout.DEFAULT_SIZE, 1022, Short.MAX_VALUE))
        );
        paneBackgroundLayout.setVerticalGroup(
            paneBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paneBackgroundLayout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addComponent(lbTitle)
                .addGap(30, 30, 30)
                .addComponent(tpMain, javax.swing.GroupLayout.PREFERRED_SIZE, 581, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
            .addGroup(paneBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lbBGGeneral, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 739, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(paneBackground, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(paneBackground, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void rbRangerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbRangerActionPerformed
        // Le di doble clic sin querer y no me deja borrarlo
    }//GEN-LAST:event_rbRangerActionPerformed

    private void btnCreateCharacterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateCharacterActionPerformed
       setCharBasics(tfName.getText() + " " + pwAccess.getText() + " " + spAge.getValue().toString() + " años");
       String optRB = (String) bgClass.getSelection().getActionCommand(); //guerrero por defecto (ver Design)
       String optCBX = (String) cbxSpecies.getSelectedItem(); //lo convierto a la fuerza
       
       taSummary.setText(charBasics + " " + optRB + " " + optCBX + " ");
       
       JOptionPane.showMessageDialog(this, "Personaje creado", "Creación exitosa", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnCreateCharacterActionPerformed

    private void btnLevelUpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLevelUpActionPerformed
        setProgressValue(progressValue+10);
        pbExperience.setValue(progressValue);
    }//GEN-LAST:event_btnLevelUpActionPerformed

    private void btnAcceptMissionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAcceptMissionActionPerformed
        //Sacar dialogo confirmación (es en él, si se acepta, donde cambia la interfaz)
        int option;
        option = JOptionPane.showConfirmDialog(this, "¿Quieres aceptar la misión?", "Aceptar la misión", JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
        switch (option){
            case 0:
                int index = lstMission.getSelectedIndex();
                lbMission.setText("Misión actual: " + lstMission.getModel().getElementAt(index));
                taSummaryCMissions.setText(taSummaryCMissions.getText() + "\n" + lstMission.getModel().getElementAt(index));
                if(index == 0){
                    lbSplitDif.setText("Dificultad fácil");
                    taCommentMission.setText("No vas a perder");
                }else if (index%2 == 0){
                    lbSplitDif.setText("Dificultad media");
                    taCommentMission.setText("Acuérdate de curarte justo antes de los combates");
                }else{
                    lbSplitDif.setText("Dificultad dificil");
                    taCommentMission.setText("Forja tu leyenda (y lleva pociones de salud)");
                }
                
                break;
            case 1:
                //NO: Que no cambie nada
                break;
            case 2:
                //CANCEL: Que no cambie nada
                break;
            case -1:
                //CLOSE: Que no cambie nada
                break;
            default:
                //Que no cambie nada
        }
    }//GEN-LAST:event_btnAcceptMissionActionPerformed

    private void btnPersonalMissionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPersonalMissionActionPerformed
        String nameMissionP = null; //inicializada
        nameMissionP =  JOptionPane.showInputDialog("Escribe el nombre de la misión: ");
        if(nameMissionP != null && nameMissionP != ""){
            lbMission.setText("Misión actual: " + nameMissionP);
            lbSplitDif.setText("Dificultad personalizada");
            taCommentMission.setText("Acuérdate de curarte justo antes de los combates");
            taSummaryCMissions.setText(taSummaryCMissions.getText() + "\n" + nameMissionP);
        }
    }//GEN-LAST:event_btnPersonalMissionActionPerformed

    private void tgbBattleModeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tgbBattleModeActionPerformed
        if(tgbBattleMode.isSelected()){
            paneBackground.setBackground(new Color(251,51,51));
        }else{
            paneBackground.setBackground(new Color(245,191,131));
        }
    }//GEN-LAST:event_tgbBattleModeActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        // Guardar tipo de combate
        String melee = "";
        String distance = "";
        String magic = "";
        if(cbMelee.isSelected()){
            melee = "melee";
        }else{
            melee = "";
        }
        if(cbDistance.isSelected()){
            distance = "a distancia";
        }else{
            distance = "";
        }
        if(cbMagic.isSelected()){
            magic = "mágico";
        }else{
            magic = "";
        }
        lbCombatType.setText("Tipo(s) de combate: " + melee + " " + distance + " " + magic);
        
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnRebootActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRebootActionPerformed
        // Quitar selección de combate e historial
        lbCombatType.setText("Tipo(s) de combate: ");
        cbMagic.setSelected(false);
        cbDistance.setSelected(false);
        cbMelee.setSelected(false);
        taSummaryCMissions.setText("");
    }//GEN-LAST:event_btnRebootActionPerformed

    private void btnExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExitActionPerformed
        // Borrar tipo de combate
        lbCombatType.setText("Tipo(s) de combate: ");
        cbMagic.setSelected(false);
        cbDistance.setSelected(false);
        cbMelee.setSelected(false);
    }//GEN-LAST:event_btnExitActionPerformed

    private void btnChgCharActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChgCharActionPerformed
       indexChar++;
       if(indexChar>=charRoutes.length){
           indexChar = 0;
       }
       setIconCharacter(new ImageIcon(getClass().getResource(charRoutes[indexChar])));
       setScaledCharacter(new ImageIcon(iconCharacter.getImage().getScaledInstance(lbImgChar.getWidth(), lbImgChar.getHeight(), Image.SCALE_SMOOTH)));
       lbImgChar.setIcon(scaledCharacter);
    }//GEN-LAST:event_btnChgCharActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(DnDPathNRO.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DnDPathNRO.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DnDPathNRO.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DnDPathNRO.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DnDPathNRO().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup bgClass;
    private javax.swing.JButton btnAcceptMission;
    private javax.swing.JButton btnChgChar;
    private javax.swing.JButton btnCreateCharacter;
    private javax.swing.JButton btnExit;
    private javax.swing.JButton btnLevelUp;
    private javax.swing.JButton btnPersonalMission;
    private javax.swing.JButton btnReboot;
    private javax.swing.JButton btnSave;
    private javax.swing.JCheckBox cbDistance;
    private javax.swing.JCheckBox cbMagic;
    private javax.swing.JCheckBox cbMelee;
    private javax.swing.JComboBox<String> cbxSpecies;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JLabel lbAge;
    private javax.swing.JLabel lbBGGeneral;
    private javax.swing.JLabel lbClass;
    private javax.swing.JLabel lbCombatType;
    private javax.swing.JLabel lbHistoryCompleted;
    private javax.swing.JLabel lbImgChar;
    private javax.swing.JLabel lbMission;
    private javax.swing.JLabel lbName;
    private javax.swing.JLabel lbPassword;
    private javax.swing.JLabel lbSpecies;
    private javax.swing.JLabel lbSplitDif;
    private javax.swing.JLabel lbSummaryCharacter;
    private javax.swing.JLabel lbTitle;
    private javax.swing.JList<String> lstMission;
    private javax.swing.JPanel paneBackground;
    private javax.swing.JPanel paneComment;
    private javax.swing.JPanel paneInScroll;
    private javax.swing.JProgressBar pbExperience;
    private javax.swing.JPanel pneStats;
    private javax.swing.JPasswordField pwAccess;
    private javax.swing.JRadioButton rbCleric;
    private javax.swing.JRadioButton rbDruid;
    private javax.swing.JRadioButton rbRanger;
    private javax.swing.JRadioButton rbRogue;
    private javax.swing.JRadioButton rbWarrior;
    private javax.swing.JRadioButton rbWizard;
    private javax.swing.JSpinner spAge;
    private javax.swing.JScrollPane spHistory;
    private javax.swing.JSplitPane spStatComment;
    private javax.swing.JTextArea taCommentMission;
    private javax.swing.JTextArea taSummary;
    private javax.swing.JTextArea taSummaryCMissions;
    private javax.swing.JPanel tbCharacter;
    private javax.swing.JToolBar tbConfig;
    private javax.swing.JPanel tbConfiguration;
    private javax.swing.JPanel tbProgress;
    private javax.swing.JTextField tfName;
    private javax.swing.JToggleButton tgbBattleMode;
    private javax.swing.JTabbedPane tpMain;
    // End of variables declaration//GEN-END:variables
}
