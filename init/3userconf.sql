CREATE USER 'quantumkeys'@'%' IDENTIFIED BY 'quantumkeys12345';

GRANT SELECT ON bd_quantumkeys.* TO 'quantumkeys'@'%';              
GRANT INSERT, UPDATE ON bd_quantumkeys.app_user TO 'quantumkeys'@'%';