package main
import ("fmt";"os";"os/exec";"strings")
func main(){
  tmp,err:=os.MkdirTemp("","ex-")
  if err!=nil{fmt.Fprintln(os.Stderr,err);os.Exit(1)}
  defer os.RemoveAll(tmp)
  os.WriteFile(tmp+"/main.rs",[]byte("fn main(){println!(\"hi\");}"),0644)

  bin:="/home/b4n1/B4N1-Frameworks/private-repos/b4n1-audit/target/release/b4n1-audit"
  out,err:=exec.Command(bin,"symbols", tmp+"/main.rs").CombinedOutput()
  if err!=nil{fmt.Fprintln(os.Stderr,err,string(out));os.Exit(1)}
  s:=strings.TrimSpace(string(out))
  fmt.Println(s[:min(len(s),120)])
  fmt.Println("OK")
}
func min(a,b int)int{if a<b{return a};return b}
