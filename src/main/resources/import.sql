INSERT INTO users (user_id,user_name,created_at,updated_at) VALUES (1,'松本',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP);
INSERT INTO users (user_id,user_name,created_at,updated_at) VALUES (2,'久保田',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP);
INSERT INTO users (user_id,user_name,created_at,updated_at) VALUES (3,'藤沼',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP);

INSERT INTO groups (group_id,group_name,created_at,updated_at) VALUES (1,'チーム友達',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP);

INSERT INTO group_members (group_id,user_id,user_name,created_at,updated_at) VALUES (1,1,'松本',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP);
INSERT INTO group_members (group_id,user_id,user_name,created_at,updated_at) VALUES (1,2,'久保田',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP);
INSERT INTO group_members (group_id,user_id,user_name,created_at,updated_at) VALUES (1,3,'藤沼',CURRENT_TIMESTAMP,CURRENT_TIMESTAMP);

INSERT INTO events (event_id,group_id,event_name,settlement,created_at,updated_at) VALUES (1,1,'大阪',false,CURRENT_TIMESTAMP,CURRENT_TIMESTAMP);