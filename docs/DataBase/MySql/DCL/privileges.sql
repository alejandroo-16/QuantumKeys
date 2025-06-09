GRANT USAGE ON *.* TO quantumkeys@localhost;                                
GRANT SELECT ON bd_quantumkeys.* TO quantumkeys@localhost;                  
GRANT INSERT, UPDATE ON bd_quantumkeys.app_user TO quantumkeys@localhost;
GRANT INSERT ON bd_quantumkeys.app_order TO quantumkeys@localhost;
GRANT INSERT ON bd_quantumkeys.item_order TO quantumkeys@localhost;
GRANT DELETE ON bd_quantumkeys.app_order TO quantumkeys@localhost;
GRANT DELETE ON bd_quantumkeys.item_order TO quantumkeys@localhost;