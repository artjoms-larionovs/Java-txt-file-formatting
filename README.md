# Java-txt-file-formatting
A program that modifies a text file by formatting the text in that file as follows:
1) Center-align all lines of text (similar to how Word does this when you select Format -> Paragraph ->
Center Text). To format the text, increase the number of space characters at the beginning and end of each line. At the end of a line,
there may be one fewer space character (be sure to add spaces at the end of each line as well).
2) Delete blank lines; each line must begin with a capital letter.
3) Insert a blank line between every two lines.
4) The length of the text lines in the resulting file must be determined based on the length of the longest text line.
For example, a file contains the following text:
qw ert yui,
op asd.
fg hjk l
z xcv.
bbb nnn mmm.
The text in the file should then be reformatted as follows:
Qw ert yui,
  Op asd.

Fg hjk l
  Z xcv.
  
Bbb nnn mmm.

The commands “print,” “format,” and ‘exit’ must be processed. Until the user enters the “exit” command,
the program must remain in an infinite loop, accepting commands and performing the corresponding actions. A description of all actions and
the command format is shown in the following table:

Command format:
print filename
where:
filename is the file name (including the path).

Actions:
Display the contents of the specified file on the screen.

Command format:
format filename
where:
filename is the file name (including the path).
Actions:
Modify the file’s contents according to the task
