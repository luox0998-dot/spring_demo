-- 初始化测试数据
INSERT INTO users (username, email) VALUES ('张三', 'zhangsan@example.com'),
                                           ('李四', 'lisi@example.com');

INSERT INTO students (studentname, email, `call`, num) VALUES
                                            ('张三', 'zhangsan@example.com', '大数据2', '16564826721'),
                                            ('李四', 'lisi@example.com', '大数据3', '14365412342');

INSERT INTO calls (callname,college) VALUES
                             ('大数据2', '商学院'),
                             ('大数据3', '科工');

INSERT INTO computers (computername,track,emil,num) VALUES
                                                           ('沈怡静', '智联平台', 'yijing@qq.com', '16564826721'),
                                                           ('言和', 'ai文物还原修复', 'lisi@example.com', '14365412342');
INSERT INTO specializeds (specializedname, xuefen) VALUES
                                                           ('大数据技术', '10800'),
                                                           ('电子商务', '12800');

INSERT INTO courses (coursename,teacher,xuefen) VALUES
                                                        ('java', '张键', '6'),
                                                        ('毛概', '林桂梅','4');
