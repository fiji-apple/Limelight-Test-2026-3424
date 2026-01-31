// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.
// imports everything from frc.robot package
package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.subsystems.Limelight.LimelightHelpers;
import edu.wpi.first.networktables.DoubleArrayEntry;
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableEntry;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.networktables.TimestampedDoubleArray;


public class Robot extends TimedRobot {
  // limelight stuff
  private static final String LIMELIGHT_NAME = "limelight-three";

  // camera setup
  private static final double CAMERA_HEIGHT = 0.254; // meters
  private static final double TAG_HEIGHT = 1.12;    // meters, actual measurement for hub.
  private static final double CAMERA_PITCH = 0.785;  // upwards tilt. RADIANS! aka 45 degrees. Update if needed
  private static final double CAMERA_YAW = 0.0; // side tilt. Positive is to the left. RADIANS!
  double angleUp;
  double distance;
  double angleSide;
  double xCoordinate;
  double yCoordinate;
  int test;

  public Robot() {}

  @Override
  public void robotInit() {
    SmartDashboard.putString("Robot Status", "Initialized");
    test = 0;
  }

  @Override
  public void robotPeriodic() {
    
    boolean hasTarget =
        LimelightHelpers.getTV(LIMELIGHT_NAME); // 1 if sees target, 0 if doesn't see target.

    double tx =
        Math.toRadians(LimelightHelpers.getTX(LIMELIGHT_NAME)); // left/right angle. RADIANS

    double ty =
        Math.toRadians(LimelightHelpers.getTY(LIMELIGHT_NAME)); // up/down angle. RADIANS

    int tagID =
        (int) LimelightHelpers.getFiducialID(LIMELIGHT_NAME); // Limelight Number.

    double ta =
        LimelightHelpers.getTA(LIMELIGHT_NAME); // Gets target area as a percentage of the image

    // update elastic. Some of these are already built in, keep for debugging.
    SmartDashboard.putBoolean("Has Target", hasTarget);
    SmartDashboard.putNumber("Horizontal Angle tx (deg)", tx);
    SmartDashboard.putNumber("Vertical Angle ty (deg)", ty);
    SmartDashboard.putNumber("Percentage of Target Area", ta);
    SmartDashboard.putNumber("AprilTag ID", tagID);

    if(hasTarget){
       angleUp = CAMERA_PITCH + ty;
       distance = (TAG_HEIGHT - CAMERA_HEIGHT)/Math.tan(angleUp);
       angleSide = CAMERA_YAW + tx;
       xCoordinate = distance * Math.sin(angleSide);
       yCoordinate = distance * Math.cos(angleSide);
    }
  
    SmartDashboard.putNumber("Distance to Tag (m)", distance);
    SmartDashboard.putNumber("X Coordinate", xCoordinate);
    SmartDashboard.putNumber("Y Coordinate", yCoordinate);
    
    
    test++;
    SmartDashboard.putNumber("Test", test);
  }

  @Override
  public void disabledInit() {}
  @Override
  public void disabledPeriodic() {}
  @Override
  public void disabledExit() {}
  @Override
  public void autonomousInit() {}
  @Override
  public void autonomousPeriodic() {}
  @Override
  public void autonomousExit() {}
  @Override
  public void teleopInit() {}
  @Override
  public void teleopPeriodic() {}
  @Override
  public void teleopExit() {}
  @Override
  public void testInit() {}
  @Override
  public void testPeriodic() {}
  @Override
  public void testExit() {}
  @Override
  public void simulationInit() {}
  @Override
  public void simulationPeriodic() {}
}
