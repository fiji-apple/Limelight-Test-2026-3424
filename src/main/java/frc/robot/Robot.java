// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.
// imports everything from frc.robot package
package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
//import edu.wpi.first.wpilibj2.command.Command;
//import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.subsystems.Limelight.LimelightHelpers;


public class Robot extends TimedRobot {
  //private Command m_autonomousCommand;
  //private RobotContainer m_robotContainer; // declares robot container
  // limelight stuff
  private static final String LIMELIGHT_NAME = "limelight";

  // camera setup
  private static final double CAMERA_HEIGHT = 0.55; // meters
  private static final double TAG_HEIGHT = 0.30;    // meters
  private static final double CAMERA_PITCH = 0.0;  // upwards tilt
  private static final double CAMERA_YAW = 0.0; // side tilt. Positive is to the left.
  double angleUp;
  double distance;
  double angleSide;
  double xCoordinate;
  double yCoordinate;

  public Robot() { // constructor
  }

  @Override
  public void robotInit() {
    //m_robotContainer = new RobotContainer(); // intitalizes the robot container. done as robot is powered on
    SmartDashboard.putString("Robot Status", "Initialized");
  }

  @Override
  public void robotPeriodic() { // done periodically, uses command scheduler
    //CommandScheduler.getInstance().run();
    
    boolean hasTarget =
        LimelightHelpers.getTV(LIMELIGHT_NAME);

    double tx =
        LimelightHelpers.getTX(LIMELIGHT_NAME); // left/right angle

    double ty =
        LimelightHelpers.getTY(LIMELIGHT_NAME); // up/down angle

    int tagID =
        (int) LimelightHelpers.getFiducialID(LIMELIGHT_NAME);

    double ta =
        LimelightHelpers.getTA(LIMELIGHT_NAME);

    SmartDashboard.putBoolean("Has Target", hasTarget);
    SmartDashboard.putNumber("Horizontal Angle tx (deg)", tx);
    SmartDashboard.putNumber("Vertical Angle ty (deg)", ty);
    SmartDashboard.putNumber("Percentage of Target Area", ta);
    SmartDashboard.putNumber("AprilTag ID", tagID);

    if(hasTarget){
       angleUp = Math.toRadians(CAMERA_PITCH + ty);
       distance = (TAG_HEIGHT - CAMERA_HEIGHT)/Math.tan(angleUp);
       angleSide = Math.toRadians(CAMERA_YAW + tx);
       xCoordinate = distance * Math.sin(angleSide);
       yCoordinate = distance * Math.cos(angleSide);
    }
  
    SmartDashboard.putNumber("Distance to Tag (m)", distance);
    SmartDashboard.putNumber("X Coordinate", xCoordinate);
    SmartDashboard.putNumber("Y Coordinate", yCoordinate);
  }

  @Override
  public void disabledInit() {} // run immediately once disabled mode
  @Override
  public void disabledPeriodic() {} // run periodically in disabled mode
  @Override
  public void disabledExit() {} // transition out of disabled mode

  @Override
  public void autonomousInit() { 
   /*  m_autonomousCommand = m_robotContainer.getAutonomousCommand();

    if (m_autonomousCommand != null) {
      m_autonomousCommand.schedule();
    } */
  }

  @Override
  public void autonomousPeriodic() {}

  @Override
  public void autonomousExit() {}

  // done at the beginning of teleop once. For example, recalibrate or zero gyros.
  @Override
  public void teleopInit() {
    /*
    if (m_autonomousCommand != null) {
      m_autonomousCommand.cancel();
    }
       */
  }

  @Override
  public void teleopPeriodic() {}

  @Override
  public void teleopExit() {}

  @Override
  public void testInit() {
    /*
    CommandScheduler.getInstance().cancelAll();
     */
  }

  @Override
  public void testPeriodic() {}

  @Override
  public void testExit() {}
// look into GUI simulaton stuff
  @Override
  public void simulationInit() {}

  @Override
  public void simulationPeriodic() {}
}
