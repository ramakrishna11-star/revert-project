uupublic class App {
	public static void main(String[] arg){
		int a=100; int b=20;
		System.out.println("Welcome to my Application);
		System.out.println("Addition is: "+(a+b));
	        System.out.println("Substraction is: "-(a-b));
		[root@ip-172-31-0-133 project]# vim App.java
[root@ip-172-31-0-133 project]# git add App.java
[root@ip-172-31-0-133 project]# git status
On branch master
Changes to be committed:
  (use "git restore --staged <file>..." to unstage)
        modified:   App.java

[root@ip-172-31-0-133 project]# git commit -m "Sub-Feature"
[master 2968d67] Sub-Feature
 1 file changed, 1 insertion(+)
[root@ip-172-31-0-133 project]# git --oneline
unknown option: --oneline
usage: git [-v | --version] [-h | --help] [-C <path>] [-c <name>=<value>]
           [--exec-path[=<path>]] [--html-path] [--man-path] [--info-path]
           [-p | --paginate | -P | --no-pager] [--no-replace-objects] [--no-lazy-fetch]
           [--no-optional-locks] [--no-advice] [--bare] [--git-dir=<path>]
           [--work-tree=<path>] [--namespace=<name>] [--config-env=<name>=<envvar>         <command> [<args>]
[root@ip-172-31-0-133 project]# git log --oneline
2968d67 (HEAD -> master) Sub-Feature
3f878a6 Add-Feature
[root@ip-172-31-0-133 project]# git remote add origin https://github.com/ramakrishna11-star/revert-project.git
[root@ip-172-31-0-133 project]# git push origin master
Username for 'https://github.com': ramakrishna11-star
Password for 'https://ramakrishna11-star@github.com':
Enumerating objects: 6, done.
Counting objects: 100% (6/6), done.
Delta compression using up to 2 threads
Compressing objects: 100% (4/4), done.
Writing objects: 100% (6/6), 605 bytes | 605.00 KiB/s, done.
Total 6 (delta 1), reused 0 (delta 0), pack-reused 0 (from 0)
remote: Resolving deltas: 100% (1/1), done.
To https://github.com/ramakrishna11-star/revert-project.git
 * [new branch]      master -> master
[root@ip-172-31-0-133 project]# vim App.java
public class App {
        public static void main(String[] arg){
                int a=100; int b=20;
                System.out.println("Welcome to my Application);
                System.out.println("Addition is: "+(a+b));
                System.out.println("Substraction is: "-(a-b));
		System.out.println("multiplication is: "-(a*b));
		System.out.println("Diviion is: "-(a/b));
        }
}
~
~
~
~
~
~
~
~
~
~
~
~
~
~
~
~
~
~
~
~
~

~
~
~
~
-- INSERT --                                                                                                           7,1           All

	}
}
